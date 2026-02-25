import { ServiceResponse } from "../ServiceResponse";
import { User } from "../../schema/User";

export class ValidateUserResponse extends ServiceResponse{    
    user: User;
}