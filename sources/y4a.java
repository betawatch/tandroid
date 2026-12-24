// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class y4a extends CameraCaptureSession.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d5a b;

    public /* synthetic */ y4a(d5a d5aVar, byte b) {
        this.a = b;
        this.b = d5aVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        d5a d5aVar = this.b;
        switch (b) {
            case 0:
                if (d5aVar.A == cameraCaptureSession) {
                    d5aVar.A = null;
                    d5aVar.C = null;
                    d5aVar.p0 = false;
                    break;
                }
                break;
            default:
                if (d5aVar.z == cameraCaptureSession) {
                    d5aVar.z = null;
                    d5aVar.B = null;
                    d5aVar.Q = false;
                    d5aVar.j.b("capture session closed");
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
                d5a d5aVar = this.b;
                if (d5aVar.n0 && d5aVar.r0 != null && cameraCaptureSession.getDevice() == d5aVar.r0) {
                    d5aVar.z("standby session configuration failed", null, true);
                    break;
                }
                break;
            default:
                cameraCaptureSession.close();
                d5a d5aVar2 = this.b;
                if (d5aVar2.y != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    d5a d5aVar3 = this.b;
                    if (device == d5aVar3.y) {
                        if (d5aVar3.z == cameraCaptureSession) {
                            d5aVar3.z = null;
                            d5aVar3.B = null;
                        }
                        if (d5aVar3.V) {
                            d5a d5aVar4 = this.b;
                            if (d5aVar4.y != null && !d5aVar4.Z) {
                                d5a d5aVar5 = this.b;
                                if (!d5aVar5.n0) {
                                    if (d5aVar5.I != a7a.c) {
                                        d5aVar5.P(new IllegalStateException("Camera capture session configuration failed"));
                                        break;
                                    } else {
                                        d5aVar5.A("60 fps session configuration failed", null);
                                        break;
                                    }
                                } else {
                                    d5aVar5.z("active session configuration failed", null, false);
                                    break;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        break;
                    } else {
                        d5aVar2 = d5aVar3;
                    }
                }
                d5aVar2.j.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        b5a b5aVar;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.V) {
                    d5a d5aVar = this.b;
                    if (d5aVar.n0 && d5aVar.r0 != null) {
                        CameraDevice device = cameraCaptureSession.getDevice();
                        d5a d5aVar2 = this.b;
                        CameraDevice cameraDevice = d5aVar2.r0;
                        if (device == cameraDevice && (surface = d5aVar2.u) != null && (b5aVar = d5aVar2.s0) != null) {
                            try {
                                d5aVar2.A = cameraCaptureSession;
                                d5aVar2.C = d5aVar2.v(cameraDevice, surface, b5aVar, false, true);
                                CaptureRequest build = this.b.C.build();
                                d5a d5aVar3 = this.b;
                                cameraCaptureSession.setRepeatingRequest(build, d5aVar3.A1, d5aVar3.n);
                                d5a d5aVar4 = this.b;
                                d5aVar4.p0 = true;
                                d5aVar4.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + d5a.y(this.b.H0));
                                this.b.o();
                                return;
                            } catch (Exception e) {
                                this.b.z("standby request submission failed", e, true);
                                return;
                            }
                        }
                    }
                }
                this.b.j.b("stale standby capture session ignored: id=" + cameraCaptureSession.getDevice().getId());
                cameraCaptureSession.close();
                return;
            default:
                if (this.b.V && this.b.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    d5a d5aVar5 = this.b;
                    CameraDevice cameraDevice2 = d5aVar5.y;
                    if (device2 == cameraDevice2) {
                        d5aVar5.z = cameraCaptureSession;
                        try {
                            d5aVar5.F = d5aVar5.G;
                            if (cameraDevice2 == null || d5aVar5.t == null) {
                                throw new IllegalStateException("Camera request surfaces are unavailable");
                            }
                            d5aVar5.B = d5aVar5.v(cameraDevice2, d5aVar5.t, d5aVar5.g(), true, true);
                            v5a v5aVar = this.b.v;
                            if (v5aVar != null) {
                                Handler handler = v5aVar.E;
                                if (v5aVar.W0 && handler != null) {
                                    handler.post(new r5a(v5aVar, (byte) 5));
                                }
                            }
                            d5a d5aVar6 = this.b;
                            boolean z = d5aVar6.n0 && d5aVar6.t0 != null;
                            boolean z2 = d5aVar6.X && !z;
                            CameraCaptureSession cameraCaptureSession2 = d5aVar6.z;
                            CaptureRequest.Builder builder = d5aVar6.B;
                            if (cameraCaptureSession2 != null && builder != null) {
                                cameraCaptureSession2.setRepeatingRequest(builder.build(), d5aVar6.A1, d5aVar6.n);
                            }
                            boolean z3 = this.b.e0;
                            d5a d5aVar7 = this.b;
                            if (z3) {
                                d5aVar7.X();
                            } else {
                                d5aVar7.n.removeCallbacks(d5aVar7.o1);
                                d5a d5aVar8 = this.b;
                                d5aVar8.n.postDelayed(d5aVar8.o1, 2000L);
                            }
                            d5a d5aVar9 = this.b;
                            if (d5aVar9.n0) {
                                d5aVar9.o0 = true;
                            }
                            if (!z) {
                                d5aVar9.X = false;
                            }
                            if (z2) {
                                d5aVar9.W = false;
                            }
                            d5aVar9.Y = z2;
                            g5a g5aVar = this.b.j;
                            StringBuilder sb = new StringBuilder("capture session configured: facing=");
                            sb.append(this.b.F);
                            sb.append(", fpsRange=");
                            sb.append(this.b.J);
                            sb.append(", elapsedMs=");
                            sb.append(d5a.y(this.b.H0));
                            sb.append(", segmentElapsedMs=");
                            sb.append(d5a.y(this.b.F0));
                            if (z2) {
                                str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + d5a.y(this.b.I0);
                            } else {
                                str = "";
                            }
                            sb.append(str);
                            g5aVar.b(sb.toString());
                            d5a d5aVar10 = this.b;
                            d5aVar10.c.post(new r4a(d5aVar10, (byte) 4));
                            d5a d5aVar11 = this.b;
                            zp8 zp8Var = d5aVar11.k;
                            y6a y6aVar = d5aVar11.F;
                            z6a z6aVar = d5aVar11.H;
                            a7a a7aVar = d5aVar11.I;
                            Size size = d5aVar11.q;
                            d5a d5aVar12 = this.b;
                            ((f7a) zp8Var.b).i.post(new f57((Object) zp8Var, (Object) new a5a(y6aVar, z6aVar, a7aVar, size, d5aVar12.N, d5aVar12.G()), z2, (byte) 22));
                            d5a d5aVar13 = this.b;
                            if (z) {
                                d5aVar13.o();
                                return;
                            }
                            y6a y6aVar2 = d5aVar13.E;
                            d5a d5aVar14 = this.b;
                            if (y6aVar2 != d5aVar14.F) {
                                d5aVar14.b0(d5aVar14.E);
                                return;
                            }
                            return;
                        } catch (Exception e2) {
                            d5a d5aVar15 = this.b;
                            if (d5aVar15.n0) {
                                d5aVar15.z("active request submission failed", e2, false);
                                return;
                            } else if (d5aVar15.I == a7a.c) {
                                d5aVar15.A("60 fps request submission rejected", e2);
                                return;
                            } else {
                                d5aVar15.P(e2);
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
