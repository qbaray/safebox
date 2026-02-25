import { User } from '../../schema/User';

export class RegisterUserRequest {
  user: User;

  constructor(user: User) {
    this.user = user;
  }
}
