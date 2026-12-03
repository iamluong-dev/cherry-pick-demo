package dev.iamluong.shop.service;

import org.springframework.stereotype.Service;

/** Doan code demo: dong bo giua 2 repo thong qua nhanh base chung. */
@Service
public class SyncDemoService {

    public String bulkUpdateMarker() {
        return "sync-demo-da-duoc-sua-tren-nhanh-feature";
    }

    public String syncMessage() {
        return "Xin chao tu nhanh base - noi dung nay giong nhau o ca 2 repo";
    }
}
