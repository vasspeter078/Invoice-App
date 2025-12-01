import { RoleDto } from "./role-dto";

export class UserDto {

    constructor(public id: number, public name: string, public username: string, public entryDate: Date, public roles: RoleDto[]) {}

}