package com.devmaster.lesson01.ioc;

class IoCService {
    public void serve() {
        System.out.println("Service is serving");
    }
}

class IoCClient {
    private IoCService ioCService;

    // Dùng DI: truyền service từ bên ngoài vào thay vì tự tạo
    public IoCClient(IoCService service) {
        this.ioCService = service;
    }

    public void doSomething() {
        ioCService.serve();
    }
}

public class IoCWithDI {
    public static void main(String[] args) {
        // Tạo đối tượng Service và truyền vào Client
        IoCService service = new IoCService();
        IoCClient client = new IoCClient(service);

        client.doSomething();
    }
}
