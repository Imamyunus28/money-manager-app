    // import {API_ENDPOINTS} from "./apiEndpoints.js";

    // const CLOUDINARY_UPLOAD_PRESET = "MoneyManager";

    // const uploadProfileImage = async (image) => {
    //     const formData = new FormData();
    //     formData.append("file", image);
    //     formData.append("upload_preset", CLOUDINARY_UPLOAD_PRESET);

    //     try {
    //         const response = await fetch(API_ENDPOINTS.UPLOAD_IMAGE, {
    //             method: "POST",
    //             body: formData
    //         });

    //         if (!response.ok) {
    //             const errorData = await response.json();
    //             throw new Error(`Cloudinary upload failed: ${errorData.error.message || response.statusText}`);
    //         }

    //         const data = await response.json();
    //         console.log('Image uploaded successfully.', data);
    //         return data.secure_url;
    //     } catch (error) {
    //         console.error("Error uploading the image", error);
    //         throw error;
    //     }
    // }

    // export default uploadProfileImage;
const uploadProfileImage = async (image) => {
    const formData = new FormData();
    formData.append("file", image);
    formData.append("upload_preset", "MoneyManager"); // unsigned preset

    const res = await fetch(
        "https://api.cloudinary.com/v1_1/dguyerusv/image/upload",
        { method: "POST", body: formData }
    );

    if (!res.ok) throw new Error("Upload failed");
    const data = await res.json();
    return data.secure_url;
};

export default uploadProfileImage;
