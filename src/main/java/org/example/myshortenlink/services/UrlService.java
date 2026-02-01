package org.example.myshortenlink.services;

import org.example.myshortenlink.dto.UrlStatDTO;

import java.util.List;

public interface UrlService {
     String shortenUrl(String url);
     String getUrlById(Long id);
     List<UrlStatDTO> getStatistics();
     void deleteUrlById(Long id);
}
