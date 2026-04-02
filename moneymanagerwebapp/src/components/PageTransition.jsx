import {motion} from "framer-motion";
import {useMemo} from "react";

const PageTransition = ({children}) => {
    // Define multiple transition variants
    const transitionVariants = [
        {
            // Fade in with slight scale
            initial: {opacity: 0, scale: 0.95},
            enter: {
                opacity: 1,
                scale: 1,
                transition: {duration: 0.4, ease: "easeInOut"},
            },
            exit: {
                opacity: 0,
                scale: 0.95,
                transition: {duration: 0.3, ease: "easeInOut"},
            },
        },
        {
            // Slide from right
            initial: {opacity: 0, x: 50},
            enter: {
                opacity: 1,
                x: 0,
                transition: {duration: 0.4, ease: "easeInOut"},
            },
            exit: {
                opacity: 0,
                x: -50,
                transition: {duration: 0.3, ease: "easeInOut"},
            },
        },
        {
            // Slide from left
            initial: {opacity: 0, x: -50},
            enter: {
                opacity: 1,
                x: 0,
                transition: {duration: 0.4, ease: "easeInOut"},
            },
            exit: {
                opacity: 0,
                x: 50,
                transition: {duration: 0.3, ease: "easeInOut"},
            },
        },
        {
            // Slide from bottom with rotation
            initial: {opacity: 0, y: 50, rotateX: 10},
            enter: {
                opacity: 1,
                y: 0,
                rotateX: 0,
                transition: {duration: 0.45, ease: "easeInOut"},
            },
            exit: {
                opacity: 0,
                y: -50,
                rotateX: -10,
                transition: {duration: 0.3, ease: "easeInOut"},
            },
        },
        {
            // Slide from top
            initial: {opacity: 0, y: -50},
            enter: {
                opacity: 1,
                y: 0,
                transition: {duration: 0.4, ease: "easeInOut"},
            },
            exit: {
                opacity: 0,
                y: 50,
                transition: {duration: 0.3, ease: "easeInOut"},
            },
        },
        {
            // Blur and fade
            initial: {opacity: 0, filter: "blur(10px)"},
            enter: {
                opacity: 1,
                filter: "blur(0px)",
                transition: {duration: 0.5, ease: "easeInOut"},
            },
            exit: {
                opacity: 0,
                filter: "blur(10px)",
                transition: {duration: 0.3, ease: "easeInOut"},
            },
        },
        {
            // Expand from center
            initial: {opacity: 0, scale: 0.8},
            enter: {
                opacity: 1,
                scale: 1,
                transition: {duration: 0.45, ease: "easeOut"},
            },
            exit: {
                opacity: 0,
                scale: 0.8,
                transition: {duration: 0.3, ease: "easeIn"},
            },
        },
        {
            // Diagonal slide (from top-left)
            initial: {opacity: 0, x: -30, y: -30},
            enter: {
                opacity: 1,
                x: 0,
                y: 0,
                transition: {duration: 0.45, ease: "easeInOut"},
            },
            exit: {
                opacity: 0,
                x: 30,
                y: 30,
                transition: {duration: 0.3, ease: "easeInOut"},
            },
        },
    ];

    // Randomly select a variant
    const selectedVariant = useMemo(() => {
        return transitionVariants[Math.floor(Math.random() * transitionVariants.length)];
    }, []);

    return (
        <motion.div
            initial="initial"
            animate="enter"
            exit="exit"
            variants={selectedVariant}
        >
            {children}
        </motion.div>
    );
};

export default PageTransition;
