package com.example.demo.Daofiles;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.demo.Entity.Userss;
import com.example.demo.Repository.UserssRepo;
import com.example.demo.services.UserssServices;

@Service
public class UserssDao implements UserssServices
{
    @Autowired
    UserssRepo r1;

    @Autowired
    Cloudinary cloudinary;

    @Override
    public void Register(Userss u1, MultipartFile image)
    {
        try
        {
            Map uploadResult = cloudinary.uploader().upload(
                    image.getBytes(),
                    ObjectUtils.emptyMap()
            );

            String imageUrl = uploadResult.get("url").toString();

            u1.setImage(imageUrl);

            r1.save(u1);

        }
        catch (IOException e)
        {
            throw new RuntimeException("Image Upload Failed");
        }
    }

    @Override
    public List<Userss> Allinfo()
    {
        return r1.findAll();
    }

    @Override
    public void delete(int id)
    {
        r1.deleteById(id);
    }
}