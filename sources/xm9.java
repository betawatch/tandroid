// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class xm9 extends CameraCaptureSession.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn9 b;

    public /* synthetic */ xm9(cn9 cn9Var, byte b) {
        this.a = b;
        this.b = cn9Var;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        cn9 cn9Var = this.b;
        switch (b) {
            case 0:
                if (cn9Var.A == cameraCaptureSession) {
                    cn9Var.A = null;
                    cn9Var.C = null;
                    cn9Var.q0 = false;
                    break;
                }
                break;
            default:
                if (cn9Var.z == cameraCaptureSession) {
                    cn9Var.z = null;
                    cn9Var.B = null;
                    cn9Var.Q = false;
                    cn9Var.j.b("capture session closed");
                    break;
                }
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        switch (this.a) {
            case 0:
                cameraCaptureSession.close();
                if (this.b.n0 && this.b.s0 != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    cn9 cn9Var = this.b;
                    if (device == cn9Var.s0) {
                        cn9Var.z("standby session configuration failed", null, true);
                        break;
                    }
                }
                break;
            default:
                cameraCaptureSession.close();
                cn9 cn9Var2 = this.b;
                if (cn9Var2.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    cn9 cn9Var3 = this.b;
                    if (device2 == cn9Var3.y) {
                        if (cn9Var3.z == cameraCaptureSession) {
                            cn9Var3.z = null;
                            cn9Var3.B = null;
                        }
                        if (cn9Var3.V) {
                            cn9 cn9Var4 = this.b;
                            if (cn9Var4.y != null && !cn9Var4.Z) {
                                boolean z = this.b.n0;
                                cn9 cn9Var5 = this.b;
                                if (!z) {
                                    if (cn9Var5.I != xo9.c) {
                                        cn9Var5.R(new IllegalStateException("Camera capture session configuration failed"));
                                        break;
                                    } else {
                                        cn9Var5.A("60 fps session configuration failed", null);
                                        break;
                                    }
                                } else {
                                    cn9Var5.z("active session configuration failed", null, false);
                                    break;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        break;
                    } else {
                        cn9Var2 = cn9Var3;
                    }
                }
                cn9Var2.j.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        an9 an9Var;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.V && this.b.n0 && this.b.s0 != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    cn9 cn9Var = this.b;
                    CameraDevice cameraDevice = cn9Var.s0;
                    if (device == cameraDevice && (surface = cn9Var.u) != null && (an9Var = cn9Var.t0) != null) {
                        try {
                            cn9Var.A = cameraCaptureSession;
                            cn9Var.C = cn9Var.v(cameraDevice, surface, an9Var, false, true);
                            CaptureRequest build = this.b.C.build();
                            cn9 cn9Var2 = this.b;
                            cameraCaptureSession.setRepeatingRequest(build, cn9Var2.B1, cn9Var2.n);
                            cn9 cn9Var3 = this.b;
                            cn9Var3.q0 = true;
                            cn9Var3.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + cn9.y(this.b.I0));
                            this.b.o();
                            return;
                        } catch (Exception e) {
                            this.b.z("standby request submission failed", e, true);
                            return;
                        }
                    }
                }
                this.b.j.b("stale standby capture session ignored: id=" + cameraCaptureSession.getDevice().getId());
                cameraCaptureSession.close();
                return;
            default:
                if (this.b.V && this.b.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    cn9 cn9Var4 = this.b;
                    CameraDevice cameraDevice2 = cn9Var4.y;
                    if (device2 == cameraDevice2) {
                        cn9Var4.z = cameraCaptureSession;
                        try {
                            cn9Var4.F = cn9Var4.G;
                            if (cameraDevice2 == null || cn9Var4.t == null) {
                                throw new IllegalStateException("Camera request surfaces are unavailable");
                            }
                            cn9Var4.B = cn9Var4.v(cameraDevice2, cn9Var4.t, cn9Var4.g(), true, true);
                            rn9 rn9Var = this.b.v;
                            if (rn9Var != null) {
                                Handler handler = rn9Var.E;
                                if (rn9Var.W0 && handler != null) {
                                    handler.post(new nn9(rn9Var, (byte) 5));
                                }
                            }
                            boolean z = this.b.n0 && this.b.u0 != null;
                            cn9 cn9Var5 = this.b;
                            boolean z2 = cn9Var5.X && !z;
                            CameraCaptureSession cameraCaptureSession2 = cn9Var5.z;
                            CaptureRequest.Builder builder = cn9Var5.B;
                            if (cameraCaptureSession2 != null && builder != null) {
                                cameraCaptureSession2.setRepeatingRequest(builder.build(), cn9Var5.B1, cn9Var5.n);
                            }
                            boolean z3 = this.b.e0;
                            cn9 cn9Var6 = this.b;
                            if (z3) {
                                cn9Var6.Z();
                            } else {
                                cn9Var6.n.removeCallbacks(cn9Var6.p1);
                                cn9 cn9Var7 = this.b;
                                cn9Var7.n.postDelayed(cn9Var7.p1, 2000L);
                            }
                            if (this.b.n0) {
                                this.b.p0 = true;
                            }
                            if (!z) {
                                this.b.X = false;
                            }
                            if (z2) {
                                this.b.W = false;
                            }
                            this.b.Y = z2;
                            fn9 fn9Var = this.b.j;
                            StringBuilder sb = new StringBuilder("capture session configured: facing=");
                            sb.append(this.b.F);
                            sb.append(", fpsRange=");
                            sb.append(this.b.J);
                            sb.append(", elapsedMs=");
                            sb.append(cn9.y(this.b.I0));
                            sb.append(", segmentElapsedMs=");
                            sb.append(cn9.y(this.b.G0));
                            if (z2) {
                                str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + cn9.y(this.b.J0);
                            } else {
                                str = "";
                            }
                            sb.append(str);
                            fn9Var.b(sb.toString());
                            cn9 cn9Var8 = this.b;
                            cn9Var8.c.post(new qm9(cn9Var8, (byte) 4));
                            cn9 cn9Var9 = this.b;
                            dk8 dk8Var = cn9Var9.k;
                            vo9 vo9Var = cn9Var9.F;
                            wo9 wo9Var = cn9Var9.H;
                            xo9 xo9Var = cn9Var9.I;
                            Size size = cn9Var9.q;
                            cn9 cn9Var10 = this.b;
                            ((bp9) dk8Var.b).i.post(new pq6((Object) dk8Var, (Object) new zm9(vo9Var, wo9Var, xo9Var, size, cn9Var10.N, cn9Var10.I()), z2, (byte) 22));
                            cn9 cn9Var11 = this.b;
                            if (z) {
                                cn9Var11.o();
                                return;
                            }
                            vo9 vo9Var2 = cn9Var11.E;
                            cn9 cn9Var12 = this.b;
                            if (vo9Var2 != cn9Var12.F) {
                                cn9Var12.d0(cn9Var12.E);
                                return;
                            }
                            return;
                        } catch (Exception e2) {
                            boolean z4 = this.b.n0;
                            cn9 cn9Var13 = this.b;
                            if (z4) {
                                cn9Var13.z("active request submission failed", e2, false);
                                return;
                            } else if (cn9Var13.I == xo9.c) {
                                cn9Var13.A("60 fps request submission rejected", e2);
                                return;
                            } else {
                                cn9Var13.R(e2);
                                return;
                            }
                        }
                    }
                }
                this.b.j.b("stale capture session ignored: deviceId=" + cameraCaptureSession.getDevice().getId());
                cameraCaptureSession.close();
                return;
        }
    }
}
