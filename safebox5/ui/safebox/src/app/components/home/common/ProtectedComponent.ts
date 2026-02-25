import { UsersService } from "src/app/services/usersServices/users.service";

export abstract class ProtectedComponent {
    
    pageTitle = "Page Title not set";

    filterDisplayed = false;

    constructor(private userService: UsersService) {
        setTimeout(() => {
            this.userService.checkLoggedUser();
        }, 250);
    }    
}