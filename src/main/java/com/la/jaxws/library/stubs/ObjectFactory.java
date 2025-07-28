
package com.la.jaxws.library.stubs;

import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.la.jaxws.library.stubs package. 
 * <p>An ObjectFactory allows you to programmatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {


    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.la.jaxws.library.stubs
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link RegisterUserRequest }
     * 
     * @return
     *     the new instance of {@link RegisterUserRequest }
     */
    public RegisterUserRequest createRegisterUserRequest() {
        return new RegisterUserRequest();
    }

    /**
     * Create an instance of {@link RegisterUserResponse }
     * 
     * @return
     *     the new instance of {@link RegisterUserResponse }
     */
    public RegisterUserResponse createRegisterUserResponse() {
        return new RegisterUserResponse();
    }

    /**
     * Create an instance of {@link ApiResponse }
     * 
     * @return
     *     the new instance of {@link ApiResponse }
     */
    public ApiResponse createApiResponse() {
        return new ApiResponse();
    }

    /**
     * Create an instance of {@link UserInfo }
     * 
     * @return
     *     the new instance of {@link UserInfo }
     */
    public UserInfo createUserInfo() {
        return new UserInfo();
    }

    /**
     * Create an instance of {@link EmailAlreadyExistsFault }
     * 
     * @return
     *     the new instance of {@link EmailAlreadyExistsFault }
     */
    public EmailAlreadyExistsFault createEmailAlreadyExistsFault() {
        return new EmailAlreadyExistsFault();
    }

}
