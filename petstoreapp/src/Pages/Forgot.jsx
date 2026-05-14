import axios from "axios";
import { useState } from "react";
import { useNavigate } from "react-router-dom";

const Forgot = () => {

    const [email, setEmail] = useState("");
    const [otp, setOtp] = useState("");
    const [isOtpSent, setIsOtpSent] = useState(false);
    const [isOtpVerified, setIsOtpVerified] = useState(false);

    const [password, setPassword] = useState("");
    const [confirmPassword, setConfirmPassword] = useState("");

    const navigate = useNavigate();

   
    const sendOtp = async () => {
        try {
            await axios.post("http://localhost:8080/user/send-otp", { email });
            alert("OTP sent to email");
            setIsOtpSent(true);
        } catch (err) {
            alert("Error sending OTP");
        }
    };

    

   
    const verifyOtp = async () => {
        try {
            await axios.post("http://localhost:8080/user/verify-otp", {
                email,
                otp
            });

            alert("OTP Verified ✅");
            setIsOtpVerified(true);

        } catch (err) {
            alert("Invalid OTP ❌");
        }
    };

   
    const resetPassword = async () => {

        if (password !== confirmPassword) {
            alert("Passwords do not match");
            return;
        }

        try {
            await axios.post("http://localhost:8080/user/reset-password", {
                email,
                newPassword: password
            });

            alert("Password reset successful 🎉");
            navigate("/login");

        } catch (err) {
            alert("Error resetting password");
        }
    };

    return (
        <div className="login-form">

            <label>Email</label>
            <input
                value={email}
                onChange={(e) => setEmail(e.target.value)}
                type="email"
                disabled={isOtpVerified}   
            />

            <button onClick={sendOtp} disabled={isOtpSent}>
                Send OTP
            </button>

           
            {isOtpSent && (
                <>
                    <label>Enter OTP</label>
                    <input
                        value={otp}
                        onChange={(e) => setOtp(e.target.value)}
                        type="text"
                    />

                    <button onClick={verifyOtp} disabled={isOtpVerified}>
                        Verify OTP
                    </button>
                </>
            )}

           
            {isOtpVerified && (
                <>
                    <label>New Password</label>
                    <input
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                        type="password"
                    />

                    <label>Confirm Password</label>
                    <input
                        value={confirmPassword}
                        onChange={(e) => setConfirmPassword(e.target.value)}
                        type="password"
                    />

                    <button onClick={resetPassword} >
                        Reset Password
                    </button>
                </>
            )}

        </div>
    );
};

export default Forgot;