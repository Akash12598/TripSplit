package com.example.demo.Daofiles;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.demo.Entity.UserProfile;

import com.example.demo.Repository.UserProfile_Repo;
import com.example.demo.services.UserProfile_Services;

@Service
public class UserProfile_Dao implements UserProfile_Services
{

    @Autowired
    UserProfile_Repo r1;

 
    @Autowired
    Cloudinary cloudinary;

    @Override
    public void Register(
            UserProfile u1,
            MultipartFile image)
    {
        try
        {
            /// USERNAME CHECK
            Optional<UserProfile> existingUser =
                    r1.findByUsername(
                            u1.getUsername()
                    );

            if(existingUser.isPresent())
            {
                throw new RuntimeException(
                        "Username Already Exists"
                );
            }

            /// PHONE CHECK
            Optional<UserProfile> existingPhone =
                    r1.findByPhoneNumber(
                            u1.getPhoneNumber()
                    );

            if(existingPhone.isPresent())
            {
                throw new RuntimeException(
                        "Phone Number Already Registered"
                );
            }

            /// IMAGE UPLOAD
            if(image != null && !image.isEmpty())
            {
                Map uploadResult =
                        cloudinary.uploader().upload(
                                image.getBytes(),
                                ObjectUtils.emptyMap()
                        );
                String imageUrl =
                        uploadResult
                                .get("url")
                                .toString();

                u1.setProfileImageUrl(imageUrl);
            }

           
            u1.setCreatedAt(
                    LocalDateTime.now()
            );

            
            UserProfile savedProfile =
                    r1.save(u1);
            
        }
        catch (IOException e)
        {
            throw new RuntimeException(
                    "Image Upload Failed"
            );
        }
    }

    @Override
    public List<UserProfile> Allinfo()
    {
        return r1.findByIsDeletedFalse();
    }

    @Override
    public void delete(String profileId)
    {
        UserProfile user =
                r1.findByProfileId(profileId)

                .orElseThrow(
                        () -> new RuntimeException(
                                "User Not Found"
                        )
                );

        user.setIsDeleted(true);

        user.setDeletedAt(
                LocalDateTime.now()
        );

        r1.save(user);
    }

    @Override
    public UserProfile updateProfile(
            String profileId,
            String fullname,
            String bio,
            String gender,
            String email,
            MultipartFile image)
    {
        try
        {
            UserProfile user =
                    r1.findByProfileId(profileId)

                    .orElseThrow(
                            () -> new RuntimeException(
                                    "User Not Found"
                            )
                    );

            /// UPDATE DATA
            user.setFullName(fullname);

            user.setBio(bio);

            user.setEmail(email);

            user.setGender(gender);

            /// UPDATE IMAGE
            if(image != null &&
                    !image.isEmpty())
            {
                Map uploadResult =
                        cloudinary.uploader().upload(
                                image.getBytes(),
                                ObjectUtils.emptyMap()
                        );

                String imageUrl =
                        uploadResult
                                .get("url")
                                .toString();

                user.setProfileImageUrl(imageUrl);
            }

            user.setUpdatedAt(LocalDateTime.now());
            return r1.save(user);
        }
        catch (IOException e)
        {
            throw new RuntimeException(
                    "Image Upload Failed"
            );
        }
    }
    @Override
    public UserProfile UserLogin(Long phoneNumber)
    {
        return r1.findByPhoneNumber(phoneNumber)

                .filter(user -> !user.getIsDeleted())

                .orElseThrow(
                        () -> new RuntimeException(
                                "User Not Found"
                        )
                );
    }

}