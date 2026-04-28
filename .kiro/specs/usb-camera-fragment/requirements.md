# Requirements Document

## Introduction

The current `CameraFragment` in the `bluepintestingtool` app uses AndroidX CameraX (`ProcessCameraProvider`, `PreviewView`, `CameraSelector`), which only supports built-in device cameras (front/back). The goal is to replace this implementation with one that supports external USB cameras (UVC devices) by leveraging the existing `libausbc` library in the project. The new fragment should detect USB camera attach/detach events, display the USB camera preview, allow switching between multiple connected USB cameras, and support image capture.

## Glossary

- **UVC**: USB Video Class — a standard protocol for USB cameras that allows them to work without device-specific drivers.
- **libausbc**: An Android library in this project (`com.jiangdg.ausbc`) that provides UVC camera support via `MultiCameraClient` and `CameraUVC`.
- **CameraFragment (libausbc)**: The abstract base class `com.jiangdg.ausbc.base.CameraFragment` that handles USB camera lifecycle, preview rendering, and device connection management.
- **MultiCameraClient**: A class in `libausbc` that monitors USB device attach/detach events and manages permissions for UVC cameras.
- **CameraRequest**: A configuration object in `libausbc` that specifies preview width, height, render mode, audio source, and preview format.
- **AspectRatioTextureView**: A `TextureView` subclass in `libausbc` that maintains aspect ratio for camera preview rendering.
- **ICameraStateCallBack**: A callback interface in `libausbc` that reports camera opened, closed, and error states.
- **BluepinCameraFragment**: The new concrete fragment class that extends `CameraFragment (libausbc)` to provide USB camera functionality in the `bluepintestingtool` app.
- **CameraSelector Label**: A UI text element that displays which camera is currently active (e.g., device name or "USB Camera").

## Requirements

### Requirement 1

**User Story:** As a tester, I want the camera fragment to detect and connect to USB cameras automatically, so that I can use external UVC cameras for testing without manual setup.

#### Acceptance Criteria

1. WHEN a USB camera is attached to the device, THE BluepinCameraFragment SHALL detect the device and initiate a permission request.
2. WHEN USB camera permission is granted, THE BluepinCameraFragment SHALL open the camera and display the preview in the camera view.
3. WHEN a USB camera is detached from the device, THE BluepinCameraFragment SHALL close the camera and clear the preview.
4. IF no USB camera is connected, THEN THE BluepinCameraFragment SHALL display a placeholder message indicating no camera is available.

### Requirement 2

**User Story:** As a tester, I want to switch between multiple connected USB cameras, so that I can test with different camera devices.

#### Acceptance Criteria

1. WHEN the user taps the switch camera button and multiple USB cameras are connected, THE BluepinCameraFragment SHALL display a list of available USB devices.
2. WHEN the user selects a different USB camera from the list, THE BluepinCameraFragment SHALL close the current camera and open the selected camera.
3. WHILE only one USB camera is connected, THE BluepinCameraFragment SHALL disable or hide the switch camera functionality.

### Requirement 3

**User Story:** As a tester, I want to see the active camera information on screen, so that I can confirm which USB camera is currently in use.

#### Acceptance Criteria

1. WHEN a USB camera is opened successfully, THE BluepinCameraFragment SHALL display the camera device name in the CameraSelector Label.
2. WHEN the camera is closed or disconnected, THE BluepinCameraFragment SHALL update the CameraSelector Label to indicate no camera is active.

### Requirement 4

**User Story:** As a tester, I want to capture images from the USB camera, so that I can save test evidence.

#### Acceptance Criteria

1. WHEN the user taps the capture button while a USB camera is open, THE BluepinCameraFragment SHALL capture an image and save it to the device storage.
2. IF the capture operation fails, THEN THE BluepinCameraFragment SHALL display an error message to the user.
3. WHEN the capture completes successfully, THE BluepinCameraFragment SHALL notify the user with the saved file path.

### Requirement 5

**User Story:** As a tester, I want the camera preview to maintain correct aspect ratio, so that the image is not distorted.

#### Acceptance Criteria

1. WHEN the USB camera preview starts, THE BluepinCameraFragment SHALL render the preview using an aspect-ratio-preserving view.
2. WHEN the preview resolution changes, THE BluepinCameraFragment SHALL update the aspect ratio of the preview view to match the new resolution.

### Requirement 6

**User Story:** As a developer, I want the camera configuration to be customizable, so that I can adjust preview resolution and format for different testing scenarios.

#### Acceptance Criteria

1. THE BluepinCameraFragment SHALL provide a default CameraRequest with 640x480 resolution, MJPEG format, and OpenGL render mode.
2. WHERE a custom CameraRequest is provided, THE BluepinCameraFragment SHALL use the custom configuration instead of the default.
3. WHEN a CameraRequest is serialized to a Bundle and deserialized back, THE BluepinCameraFragment SHALL produce an equivalent CameraRequest object.
