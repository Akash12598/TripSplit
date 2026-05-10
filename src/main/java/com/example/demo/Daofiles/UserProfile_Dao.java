package com.example.demo.Daofiles;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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
    public void Register(UserProfile u1, MultipartFile image)
    {
        try
        {
            Map uploadResult = cloudinary.uploader().upload(
                    image.getBytes(),
                    ObjectUtils.emptyMap()
            );

            String imageUrl = uploadResult.get("url").toString();

            u1.setProfileImageUrl(imageUrl);

            r1.save(u1);

        }
        catch (IOException e)
        {
            throw new RuntimeException("Image Upload Failed");
        }
    }

    @Override
    public List<UserProfile> Allinfo()
    {
        return r1.findAll();
    }
    

    @Override
    public void delete(String profileId)
    {
        UserProfile user = r1.findAll()
                .stream()
                .filter(x -> x.getProfileId().equals(profileId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        user.setIsDeleted(true);

        user.setDeletedAt(LocalDateTime.now());

        r1.save(user);
    }
}
