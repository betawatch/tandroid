// default package

import android.content.Context;
import android.os.RemoteException;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class z54 implements ri8 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public z54(gz6 gz6Var, ej8 ej8Var) {
        this.a = (byte) 2;
        this.b = new WeakReference(gz6Var);
        this.c = new WeakReference(ej8Var);
    }

    @Override // ri8
    public final void A(int i, si8 si8Var, si8 si8Var2) {
        u8f u8fVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                tp6 tp6Var = (tp6) obj;
                if (i == 1) {
                    long j = tp6Var.c;
                    if (j != -9223372036854775807L) {
                        tp6Var.d(j, si8Var.f);
                    }
                    tp6Var.c = ((m64) this.b).j() ? si8Var2.f : -9223372036854775807L;
                    pm.r(tp6Var.e);
                    break;
                }
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    if (((ej8) ((WeakReference) obj).get()) != null) {
                        aj8 aj8Var = a.s;
                        v54 v54Var = aj8Var.a;
                        int i2 = aj8Var.b;
                        i9a i9aVar = aj8Var.c;
                        di8 di8Var = aj8Var.g;
                        int i3 = aj8Var.h;
                        boolean z2 = aj8Var.i;
                        dze dzeVar = aj8Var.j;
                        int i4 = aj8Var.k;
                        bpf bpfVar = aj8Var.l;
                        xu6 xu6Var = aj8Var.m;
                        float f = aj8Var.n;
                        float f2 = aj8Var.o;
                        int i5 = aj8Var.p;
                        h10 h10Var = aj8Var.q;
                        t33 t33Var = aj8Var.r;
                        of3 of3Var = aj8Var.s;
                        int i6 = aj8Var.t;
                        boolean z3 = aj8Var.u;
                        boolean z4 = aj8Var.v;
                        int i7 = aj8Var.w;
                        boolean z5 = aj8Var.x;
                        boolean z6 = aj8Var.y;
                        int i8 = aj8Var.z;
                        int i9 = aj8Var.A;
                        xu6 xu6Var2 = aj8Var.B;
                        long j2 = aj8Var.C;
                        long j3 = aj8Var.D;
                        long j4 = aj8Var.E;
                        w8f w8fVar = aj8Var.F;
                        u8f u8fVar2 = aj8Var.G;
                        try {
                            if (!dzeVar.p()) {
                                u8fVar = u8fVar2;
                                if (i9aVar.a.b >= dzeVar.o()) {
                                    z = false;
                                    d7i.q(z);
                                    a.s = new aj8(v54Var, i2, i9aVar, si8Var, si8Var2, i, di8Var, i3, z2, bpfVar, dzeVar, i4, xu6Var, f, f2, h10Var, i5, t33Var, of3Var, i6, z3, z4, i7, i8, i9, z5, z6, xu6Var2, j2, j3, j4, w8fVar, u8fVar);
                                    a.c.a(true, true);
                                    yz6 yz6Var = (yz6) a.h.l.e;
                                    gz6 gz6Var = yz6Var.j;
                                    gz6Var.t();
                                    yz6Var.q0(gz6Var.t);
                                    break;
                                }
                            } else {
                                u8fVar = u8fVar2;
                            }
                            yz6 yz6Var2 = (yz6) a.h.l.e;
                            gz6 gz6Var2 = yz6Var2.j;
                            gz6Var2.t();
                            yz6Var2.q0(gz6Var2.t);
                        } catch (RemoteException e) {
                            dog.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        z = true;
                        d7i.q(z);
                        a.s = new aj8(v54Var, i2, i9aVar, si8Var, si8Var2, i, di8Var, i3, z2, bpfVar, dzeVar, i4, xu6Var, f, f2, h10Var, i5, t33Var, of3Var, i6, z3, z4, i7, i8, i9, z5, z6, xu6Var2, j2, j3, j4, w8fVar, u8fVar);
                        a.c.a(true, true);
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void B(xu6 xu6Var) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    if (((ej8) ((WeakReference) this.c).get()) != null) {
                        aj8 aj8Var = a.s;
                        v54 v54Var = aj8Var.a;
                        int i = aj8Var.b;
                        i9a i9aVar = aj8Var.c;
                        si8 si8Var = aj8Var.d;
                        si8 si8Var2 = aj8Var.e;
                        int i2 = aj8Var.f;
                        di8 di8Var = aj8Var.g;
                        int i3 = aj8Var.h;
                        boolean z = aj8Var.i;
                        dze dzeVar = aj8Var.j;
                        int i4 = aj8Var.k;
                        bpf bpfVar = aj8Var.l;
                        xu6 xu6Var2 = aj8Var.m;
                        float f = aj8Var.n;
                        float f2 = aj8Var.o;
                        int i5 = aj8Var.p;
                        h10 h10Var = aj8Var.q;
                        t33 t33Var = aj8Var.r;
                        of3 of3Var = aj8Var.s;
                        int i6 = aj8Var.t;
                        boolean z2 = aj8Var.u;
                        boolean z3 = aj8Var.v;
                        int i7 = aj8Var.w;
                        boolean z4 = aj8Var.x;
                        boolean z5 = aj8Var.y;
                        int i8 = aj8Var.z;
                        int i9 = aj8Var.A;
                        long j = aj8Var.C;
                        long j2 = aj8Var.D;
                        long j3 = aj8Var.E;
                        w8f w8fVar = aj8Var.F;
                        u8f u8fVar = aj8Var.G;
                        d7i.q(dzeVar.p() || i9aVar.a.b < dzeVar.o());
                        a.s = new aj8(v54Var, i, i9aVar, si8Var, si8Var2, i2, di8Var, i3, z, bpfVar, dzeVar, i4, xu6Var2, f, f2, h10Var, i5, t33Var, of3Var, i6, z2, z3, i7, i8, i9, z4, z5, xu6Var, j, j2, j3, w8fVar, u8fVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.z();
                            break;
                        } catch (RemoteException e) {
                            dog.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void C(xu6 xu6Var) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    aj8 aj8Var = a.s;
                    v54 v54Var = aj8Var.a;
                    int i = aj8Var.b;
                    i9a i9aVar = aj8Var.c;
                    si8 si8Var = aj8Var.d;
                    si8 si8Var2 = aj8Var.e;
                    int i2 = aj8Var.f;
                    di8 di8Var = aj8Var.g;
                    int i3 = aj8Var.h;
                    boolean z = aj8Var.i;
                    dze dzeVar = aj8Var.j;
                    int i4 = aj8Var.k;
                    bpf bpfVar = aj8Var.l;
                    float f = aj8Var.n;
                    float f2 = aj8Var.o;
                    int i5 = aj8Var.p;
                    h10 h10Var = aj8Var.q;
                    t33 t33Var = aj8Var.r;
                    of3 of3Var = aj8Var.s;
                    int i6 = aj8Var.t;
                    boolean z2 = aj8Var.u;
                    boolean z3 = aj8Var.v;
                    int i7 = aj8Var.w;
                    boolean z4 = aj8Var.x;
                    boolean z5 = aj8Var.y;
                    int i8 = aj8Var.z;
                    int i9 = aj8Var.A;
                    xu6 xu6Var2 = aj8Var.B;
                    long j = aj8Var.C;
                    long j2 = aj8Var.D;
                    long j3 = aj8Var.E;
                    w8f w8fVar = aj8Var.F;
                    u8f u8fVar = aj8Var.G;
                    d7i.q(dzeVar.p() || i9aVar.a.b < dzeVar.o());
                    a.s = new aj8(v54Var, i, i9aVar, si8Var, si8Var2, i2, di8Var, i3, z, bpfVar, dzeVar, i4, xu6Var, f, f2, h10Var, i5, t33Var, of3Var, i6, z2, z3, i7, i8, i9, z4, z5, xu6Var2, j, j2, j3, w8fVar, u8fVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.t(xu6Var);
                        break;
                    } catch (RemoteException e) {
                        dog.e("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void D(dze dzeVar, int i) {
        si8 si8Var;
        w8f w8fVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                qy qyVar = (qy) this.b;
                oa0 oa0Var = (oa0) obj;
                try {
                    cze czeVar = new cze();
                    dzeVar.n(0, czeVar);
                    if (!czeVar.j) {
                        if (oa0Var.a == 1) {
                            long j = czeVar.l;
                            oa0Var.b = j;
                            oa0Var.a = (j <= 0 || j == -9223372036854775807L) ? (byte) 3 : (byte) 2;
                            qyVar.f(j);
                        } else {
                            long j2 = oa0Var.b;
                            if (j2 != -9223372036854775807L) {
                                d7i.r(Math.abs(j2 - czeVar.l) <= 20000, "Unexpected duration change: old=%s, new=%s", oa0Var.b, czeVar.l);
                            }
                        }
                    }
                    break;
                } catch (RuntimeException e) {
                    qyVar.a(j74.a(1000, e));
                    return;
                }
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    ej8 ej8Var = (ej8) ((WeakReference) obj).get();
                    if (ej8Var != null) {
                        i9a R0 = ej8Var.R0();
                        if (i == 0 && a.s.j.p()) {
                            aj8 aj8Var = a.s;
                            v54 v54Var = aj8Var.a;
                            int i2 = aj8Var.b;
                            i9a i9aVar = aj8Var.c;
                            int i3 = aj8Var.f;
                            di8 di8Var = aj8Var.g;
                            int i4 = aj8Var.h;
                            boolean z2 = aj8Var.i;
                            dze dzeVar2 = aj8Var.j;
                            int i5 = aj8Var.k;
                            bpf bpfVar = aj8Var.l;
                            xu6 xu6Var = aj8Var.m;
                            float f = aj8Var.n;
                            float f2 = aj8Var.o;
                            int i6 = aj8Var.p;
                            h10 h10Var = aj8Var.q;
                            t33 t33Var = aj8Var.r;
                            of3 of3Var = aj8Var.s;
                            int i7 = aj8Var.t;
                            boolean z3 = aj8Var.u;
                            boolean z4 = aj8Var.v;
                            int i8 = aj8Var.w;
                            boolean z5 = aj8Var.x;
                            boolean z6 = aj8Var.y;
                            int i9 = aj8Var.z;
                            int i10 = aj8Var.A;
                            xu6 xu6Var2 = aj8Var.B;
                            long j3 = aj8Var.C;
                            long j4 = aj8Var.D;
                            long j5 = aj8Var.E;
                            w8f w8fVar2 = aj8Var.F;
                            u8f u8fVar = aj8Var.G;
                            si8 si8Var2 = aj8Var.e;
                            si8 si8Var3 = R0.a;
                            if (dzeVar2.p()) {
                                si8Var = si8Var2;
                                w8fVar = w8fVar2;
                            } else {
                                si8Var = si8Var2;
                                w8fVar = w8fVar2;
                                if (i9aVar.a.b >= dzeVar2.o()) {
                                    z = false;
                                    d7i.q(z);
                                    a.s = new aj8(v54Var, i2, i9aVar, si8Var, si8Var3, i3, di8Var, i4, z2, bpfVar, dzeVar2, i5, xu6Var, f, f2, h10Var, i6, t33Var, of3Var, i7, z3, z4, i8, i9, i10, z5, z6, xu6Var2, j3, j4, j5, w8fVar, u8fVar);
                                }
                            }
                            z = true;
                            d7i.q(z);
                            a.s = new aj8(v54Var, i2, i9aVar, si8Var, si8Var3, i3, di8Var, i4, z2, bpfVar, dzeVar2, i5, xu6Var, f, f2, h10Var, i6, t33Var, of3Var, i7, z3, z4, i8, i9, i10, z5, z6, xu6Var2, j3, j4, j5, w8fVar, u8fVar);
                        }
                        a.s = a.s.c(dzeVar, R0, i);
                        a.c.a(false, true);
                        try {
                            a.h.l.x(dzeVar);
                            break;
                        } catch (RemoteException e2) {
                            dog.e("MediaSessionImpl", "Exception in using media1 API", e2);
                        }
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void E(v54 v54Var) {
        byte b = this.a;
    }

    @Override // ri8
    public final void F(v54 v54Var) {
        String str;
        u8f u8fVar;
        boolean z;
        switch (this.a) {
            case 0:
                Throwable cause = v54Var.getCause();
                if (!(cause instanceof x64) || ((x64) cause).a != 1) {
                    ca9 ca9Var = j74.b;
                    int i = v54Var.a;
                    if (i == -100) {
                        str = "ERROR_CODE_DISCONNECTED";
                    } else if (i == -6) {
                        str = "ERROR_CODE_NOT_SUPPORTED";
                    } else if (i == -4) {
                        str = "ERROR_CODE_PERMISSION_DENIED";
                    } else if (i == -3) {
                        str = "ERROR_CODE_BAD_VALUE";
                    } else if (i == -2) {
                        str = "ERROR_CODE_INVALID_STATE";
                    } else if (i == 7000) {
                        str = "ERROR_CODE_VIDEO_FRAME_PROCESSOR_INIT_FAILED";
                    } else if (i != 7001) {
                        switch (i) {
                            case -110:
                                str = "ERROR_CODE_CONTENT_ALREADY_PLAYING";
                                break;
                            case -109:
                                str = "ERROR_CODE_END_OF_PLAYLIST";
                                break;
                            case -108:
                                str = "ERROR_CODE_SETUP_REQUIRED";
                                break;
                            case -107:
                                str = "ERROR_CODE_SKIP_LIMIT_REACHED";
                                break;
                            case -106:
                                str = "ERROR_CODE_NOT_AVAILABLE_IN_REGION";
                                break;
                            case -105:
                                str = "ERROR_CODE_PARENTAL_CONTROL_RESTRICTED";
                                break;
                            case -104:
                                str = "ERROR_CODE_CONCURRENT_STREAM_LIMIT";
                                break;
                            case -103:
                                str = "ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED";
                                break;
                            case -102:
                                str = "ERROR_CODE_AUTHENTICATION_EXPIRED";
                                break;
                            default:
                                switch (i) {
                                    case 1000:
                                        str = "ERROR_CODE_UNSPECIFIED";
                                        break;
                                    case 1001:
                                        str = "ERROR_CODE_REMOTE_ERROR";
                                        break;
                                    case 1002:
                                        str = "ERROR_CODE_BEHIND_LIVE_WINDOW";
                                        break;
                                    case 1003:
                                        str = "ERROR_CODE_TIMEOUT";
                                        break;
                                    case 1004:
                                        str = "ERROR_CODE_FAILED_RUNTIME_CHECK";
                                        break;
                                    default:
                                        switch (i) {
                                            case 2000:
                                                str = "ERROR_CODE_IO_UNSPECIFIED";
                                                break;
                                            case 2001:
                                                str = "ERROR_CODE_IO_NETWORK_CONNECTION_FAILED";
                                                break;
                                            case 2002:
                                                str = "ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT";
                                                break;
                                            case 2003:
                                                str = "ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE";
                                                break;
                                            case 2004:
                                                str = "ERROR_CODE_IO_BAD_HTTP_STATUS";
                                                break;
                                            case 2005:
                                                str = "ERROR_CODE_IO_FILE_NOT_FOUND";
                                                break;
                                            case 2006:
                                                str = "ERROR_CODE_IO_NO_PERMISSION";
                                                break;
                                            case 2007:
                                                str = "ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED";
                                                break;
                                            case 2008:
                                                str = "ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE";
                                                break;
                                            default:
                                                switch (i) {
                                                    case 3001:
                                                        str = "ERROR_CODE_PARSING_CONTAINER_MALFORMED";
                                                        break;
                                                    case 3002:
                                                        str = "ERROR_CODE_PARSING_MANIFEST_MALFORMED";
                                                        break;
                                                    case 3003:
                                                        str = "ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED";
                                                        break;
                                                    case 3004:
                                                        str = "ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED";
                                                        break;
                                                    default:
                                                        switch (i) {
                                                            case 4001:
                                                                str = "ERROR_CODE_DECODER_INIT_FAILED";
                                                                break;
                                                            case 4002:
                                                                str = "ERROR_CODE_DECODER_QUERY_FAILED";
                                                                break;
                                                            case 4003:
                                                                str = "ERROR_CODE_DECODING_FAILED";
                                                                break;
                                                            case 4004:
                                                                str = "ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES";
                                                                break;
                                                            case 4005:
                                                                str = "ERROR_CODE_DECODING_FORMAT_UNSUPPORTED";
                                                                break;
                                                            case 4006:
                                                                str = "ERROR_CODE_DECODING_RESOURCES_RECLAIMED";
                                                                break;
                                                            default:
                                                                switch (i) {
                                                                    case 5001:
                                                                        str = "ERROR_CODE_AUDIO_TRACK_INIT_FAILED";
                                                                        break;
                                                                    case 5002:
                                                                        str = "ERROR_CODE_AUDIO_TRACK_WRITE_FAILED";
                                                                        break;
                                                                    case 5003:
                                                                        str = "ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED";
                                                                        break;
                                                                    case 5004:
                                                                        str = "ERROR_CODE_AUDIO_TRACK_OFFLOAD_INIT_FAILED";
                                                                        break;
                                                                    default:
                                                                        switch (i) {
                                                                            case 6000:
                                                                                str = "ERROR_CODE_DRM_UNSPECIFIED";
                                                                                break;
                                                                            case 6001:
                                                                                str = "ERROR_CODE_DRM_SCHEME_UNSUPPORTED";
                                                                                break;
                                                                            case 6002:
                                                                                str = "ERROR_CODE_DRM_PROVISIONING_FAILED";
                                                                                break;
                                                                            case 6003:
                                                                                str = "ERROR_CODE_DRM_CONTENT_ERROR";
                                                                                break;
                                                                            case 6004:
                                                                                str = "ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED";
                                                                                break;
                                                                            case 6005:
                                                                                str = "ERROR_CODE_DRM_DISALLOWED_OPERATION";
                                                                                break;
                                                                            case 6006:
                                                                                str = "ERROR_CODE_DRM_SYSTEM_ERROR";
                                                                                break;
                                                                            case 6007:
                                                                                str = "ERROR_CODE_DRM_DEVICE_REVOKED";
                                                                                break;
                                                                            case 6008:
                                                                                str = "ERROR_CODE_DRM_LICENSE_EXPIRED";
                                                                                break;
                                                                            default:
                                                                                if (i < 1000000) {
                                                                                    str = "invalid error code";
                                                                                    break;
                                                                                } else {
                                                                                    str = "custom error code";
                                                                                    break;
                                                                                }
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                    } else {
                        str = "ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED";
                    }
                    Object obj = ca9Var.get(str);
                    ((qy) this.b).a(j74.a(((Integer) (obj != null ? obj : 1000)).intValue(), v54Var));
                    break;
                } else {
                    dog.e("ExoPlayerAssetLoader", "Releasing the player timed out.", v54Var);
                    break;
                }
                break;
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    if (((ej8) ((WeakReference) this.c).get()) != null) {
                        aj8 aj8Var = a.s;
                        int i2 = aj8Var.b;
                        i9a i9aVar = aj8Var.c;
                        si8 si8Var = aj8Var.d;
                        si8 si8Var2 = aj8Var.e;
                        int i3 = aj8Var.f;
                        di8 di8Var = aj8Var.g;
                        int i4 = aj8Var.h;
                        boolean z2 = aj8Var.i;
                        dze dzeVar = aj8Var.j;
                        int i5 = aj8Var.k;
                        bpf bpfVar = aj8Var.l;
                        xu6 xu6Var = aj8Var.m;
                        float f = aj8Var.n;
                        float f2 = aj8Var.o;
                        int i6 = aj8Var.p;
                        h10 h10Var = aj8Var.q;
                        t33 t33Var = aj8Var.r;
                        of3 of3Var = aj8Var.s;
                        int i7 = aj8Var.t;
                        boolean z3 = aj8Var.u;
                        boolean z4 = aj8Var.v;
                        int i8 = aj8Var.w;
                        boolean z5 = aj8Var.x;
                        boolean z6 = aj8Var.y;
                        int i9 = aj8Var.z;
                        int i10 = aj8Var.A;
                        xu6 xu6Var2 = aj8Var.B;
                        long j = aj8Var.C;
                        long j2 = aj8Var.D;
                        long j3 = aj8Var.E;
                        w8f w8fVar = aj8Var.F;
                        u8f u8fVar2 = aj8Var.G;
                        try {
                            if (!dzeVar.p()) {
                                u8fVar = u8fVar2;
                                if (i9aVar.a.b >= dzeVar.o()) {
                                    z = false;
                                    d7i.q(z);
                                    a.s = new aj8(v54Var, i2, i9aVar, si8Var, si8Var2, i3, di8Var, i4, z2, bpfVar, dzeVar, i5, xu6Var, f, f2, h10Var, i6, t33Var, of3Var, i7, z3, z4, i8, i9, i10, z5, z6, xu6Var2, j, j2, j3, w8fVar, u8fVar);
                                    a.c.a(true, true);
                                    yz6 yz6Var = (yz6) a.h.l.e;
                                    gz6 gz6Var = yz6Var.j;
                                    gz6Var.t();
                                    yz6Var.q0(gz6Var.t);
                                    break;
                                }
                            } else {
                                u8fVar = u8fVar2;
                            }
                            yz6 yz6Var2 = (yz6) a.h.l.e;
                            gz6 gz6Var2 = yz6Var2.j;
                            gz6Var2.t();
                            yz6Var2.q0(gz6Var2.t);
                        } catch (RemoteException e) {
                            dog.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        z = true;
                        d7i.q(z);
                        a.s = new aj8(v54Var, i2, i9aVar, si8Var, si8Var2, i3, di8Var, i4, z2, bpfVar, dzeVar, i5, xu6Var, f, f2, h10Var, i6, t33Var, of3Var, i7, z3, z4, i8, i9, i10, z5, z6, xu6Var2, j, j2, j3, w8fVar, u8fVar);
                        a.c.a(true, true);
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void G(da9 da9Var) {
        byte b = this.a;
    }

    @Override // ri8
    public final void I(int i, boolean z) {
        byte b = this.a;
    }

    @Override // ri8
    public final void K(di8 di8Var) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    if (((ej8) ((WeakReference) this.c).get()) != null) {
                        aj8 aj8Var = a.s;
                        v54 v54Var = aj8Var.a;
                        int i = aj8Var.b;
                        i9a i9aVar = aj8Var.c;
                        si8 si8Var = aj8Var.d;
                        si8 si8Var2 = aj8Var.e;
                        int i2 = aj8Var.f;
                        int i3 = aj8Var.h;
                        boolean z = aj8Var.i;
                        dze dzeVar = aj8Var.j;
                        int i4 = aj8Var.k;
                        bpf bpfVar = aj8Var.l;
                        xu6 xu6Var = aj8Var.m;
                        float f = aj8Var.n;
                        float f2 = aj8Var.o;
                        int i5 = aj8Var.p;
                        h10 h10Var = aj8Var.q;
                        t33 t33Var = aj8Var.r;
                        of3 of3Var = aj8Var.s;
                        int i6 = aj8Var.t;
                        boolean z2 = aj8Var.u;
                        boolean z3 = aj8Var.v;
                        int i7 = aj8Var.w;
                        boolean z4 = aj8Var.x;
                        boolean z5 = aj8Var.y;
                        int i8 = aj8Var.z;
                        int i9 = aj8Var.A;
                        xu6 xu6Var2 = aj8Var.B;
                        long j = aj8Var.C;
                        long j2 = aj8Var.D;
                        long j3 = aj8Var.E;
                        w8f w8fVar = aj8Var.F;
                        u8f u8fVar = aj8Var.G;
                        d7i.q(dzeVar.p() || i9aVar.a.b < dzeVar.o());
                        a.s = new aj8(v54Var, i, i9aVar, si8Var, si8Var2, i2, di8Var, i3, z, bpfVar, dzeVar, i4, xu6Var, f, f2, h10Var, i5, t33Var, of3Var, i6, z2, z3, i7, i8, i9, z4, z5, xu6Var2, j, j2, j3, w8fVar, u8fVar);
                        a.c.a(true, true);
                        try {
                            yz6 yz6Var = (yz6) a.h.l.e;
                            gz6 gz6Var = yz6Var.j;
                            gz6Var.t();
                            yz6Var.q0(gz6Var.t);
                            break;
                        } catch (RemoteException e) {
                            dog.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void L(pi8 pi8Var) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    if (((ej8) ((WeakReference) this.c).get()) != null) {
                        a.f(pi8Var);
                        break;
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void M(tg7 tg7Var) {
        byte b = this.a;
    }

    @Override // ri8
    public final void N(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    if (((ej8) ((WeakReference) this.c).get()) != null) {
                        a.d(new cn0(i, i2, (byte) 3));
                        break;
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void P(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                m64 m64Var = (m64) this.b;
                tp6 tp6Var = (tp6) obj;
                rw5 rw5Var = tp6Var.e;
                if (z) {
                    tp6Var.c = m64Var.l();
                } else {
                    long l = m64Var.l();
                    long j = tp6Var.c;
                    if (j != -9223372036854775807L && l > j) {
                        tp6Var.d(j, l);
                    }
                    tp6Var.c = -9223372036854775807L;
                }
                pm.r(rw5Var);
                if (!z) {
                    pm.i3(rw5Var, 60000L);
                    break;
                }
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    if (((ej8) ((WeakReference) obj).get()) != null) {
                        aj8 aj8Var = a.s;
                        v54 v54Var = aj8Var.a;
                        int i = aj8Var.b;
                        i9a i9aVar = aj8Var.c;
                        si8 si8Var = aj8Var.d;
                        si8 si8Var2 = aj8Var.e;
                        int i2 = aj8Var.f;
                        di8 di8Var = aj8Var.g;
                        int i3 = aj8Var.h;
                        boolean z2 = aj8Var.i;
                        dze dzeVar = aj8Var.j;
                        int i4 = aj8Var.k;
                        bpf bpfVar = aj8Var.l;
                        xu6 xu6Var = aj8Var.m;
                        float f = aj8Var.n;
                        float f2 = aj8Var.o;
                        int i5 = aj8Var.p;
                        h10 h10Var = aj8Var.q;
                        t33 t33Var = aj8Var.r;
                        of3 of3Var = aj8Var.s;
                        int i6 = aj8Var.t;
                        boolean z3 = aj8Var.u;
                        boolean z4 = aj8Var.v;
                        int i7 = aj8Var.w;
                        boolean z5 = aj8Var.y;
                        int i8 = aj8Var.z;
                        int i9 = aj8Var.A;
                        xu6 xu6Var2 = aj8Var.B;
                        long j2 = aj8Var.C;
                        long j3 = aj8Var.D;
                        long j4 = aj8Var.E;
                        w8f w8fVar = aj8Var.F;
                        u8f u8fVar = aj8Var.G;
                        d7i.q(dzeVar.p() || i9aVar.a.b < dzeVar.o());
                        a.s = new aj8(v54Var, i, i9aVar, si8Var, si8Var2, i2, di8Var, i3, z2, bpfVar, dzeVar, i4, xu6Var, f, f2, h10Var, i5, t33Var, of3Var, i6, z3, z4, i7, i8, i9, z, z5, xu6Var2, j2, j3, j4, w8fVar, u8fVar);
                        a.c.a(true, true);
                        try {
                            yz6 yz6Var = (yz6) a.h.l.e;
                            gz6 gz6Var = yz6Var.j;
                            gz6Var.t();
                            yz6Var.q0(gz6Var.t);
                        } catch (RemoteException e) {
                            dog.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        break;
                    }
                }
                break;
        }
    }

    public final gz6 a() {
        return (gz6) ((WeakReference) this.b).get();
    }

    @Override // ri8
    public final void d(int i) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    if (((ej8) ((WeakReference) this.c).get()) != null) {
                        aj8 aj8Var = a.s;
                        v54 v54Var = aj8Var.a;
                        int i2 = aj8Var.b;
                        i9a i9aVar = aj8Var.c;
                        si8 si8Var = aj8Var.d;
                        si8 si8Var2 = aj8Var.e;
                        int i3 = aj8Var.f;
                        di8 di8Var = aj8Var.g;
                        int i4 = aj8Var.h;
                        boolean z = aj8Var.i;
                        dze dzeVar = aj8Var.j;
                        int i5 = aj8Var.k;
                        bpf bpfVar = aj8Var.l;
                        xu6 xu6Var = aj8Var.m;
                        float f = aj8Var.n;
                        float f2 = aj8Var.o;
                        h10 h10Var = aj8Var.q;
                        t33 t33Var = aj8Var.r;
                        of3 of3Var = aj8Var.s;
                        int i6 = aj8Var.t;
                        boolean z2 = aj8Var.u;
                        boolean z3 = aj8Var.v;
                        int i7 = aj8Var.w;
                        boolean z4 = aj8Var.x;
                        boolean z5 = aj8Var.y;
                        int i8 = aj8Var.z;
                        int i9 = aj8Var.A;
                        xu6 xu6Var2 = aj8Var.B;
                        long j = aj8Var.C;
                        long j2 = aj8Var.D;
                        long j3 = aj8Var.E;
                        w8f w8fVar = aj8Var.F;
                        u8f u8fVar = aj8Var.G;
                        d7i.q(dzeVar.p() || i9aVar.a.b < dzeVar.o());
                        a.s = new aj8(v54Var, i2, i9aVar, si8Var, si8Var2, i3, di8Var, i4, z, bpfVar, dzeVar, i5, xu6Var, f, f2, h10Var, i, t33Var, of3Var, i6, z2, z3, i7, i8, i9, z4, z5, xu6Var2, j, j2, j3, w8fVar, u8fVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                            break;
                        } catch (RemoteException e) {
                            dog.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void g(int i) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    if (((ej8) ((WeakReference) this.c).get()) != null) {
                        aj8 aj8Var = a.s;
                        v54 v54Var = aj8Var.a;
                        int i2 = aj8Var.b;
                        i9a i9aVar = aj8Var.c;
                        si8 si8Var = aj8Var.d;
                        si8 si8Var2 = aj8Var.e;
                        int i3 = aj8Var.f;
                        di8 di8Var = aj8Var.g;
                        boolean z = aj8Var.i;
                        dze dzeVar = aj8Var.j;
                        int i4 = aj8Var.k;
                        bpf bpfVar = aj8Var.l;
                        xu6 xu6Var = aj8Var.m;
                        float f = aj8Var.n;
                        float f2 = aj8Var.o;
                        int i5 = aj8Var.p;
                        h10 h10Var = aj8Var.q;
                        t33 t33Var = aj8Var.r;
                        of3 of3Var = aj8Var.s;
                        int i6 = aj8Var.t;
                        boolean z2 = aj8Var.u;
                        boolean z3 = aj8Var.v;
                        int i7 = aj8Var.w;
                        boolean z4 = aj8Var.x;
                        boolean z5 = aj8Var.y;
                        int i8 = aj8Var.z;
                        int i9 = aj8Var.A;
                        xu6 xu6Var2 = aj8Var.B;
                        long j = aj8Var.C;
                        long j2 = aj8Var.D;
                        long j3 = aj8Var.E;
                        w8f w8fVar = aj8Var.F;
                        u8f u8fVar = aj8Var.G;
                        d7i.q(dzeVar.p() || i9aVar.a.b < dzeVar.o());
                        a.s = new aj8(v54Var, i2, i9aVar, si8Var, si8Var2, i3, di8Var, i, z, bpfVar, dzeVar, i4, xu6Var, f, f2, h10Var, i5, t33Var, of3Var, i6, z2, z3, i7, i8, i9, z4, z5, xu6Var2, j, j2, j3, w8fVar, u8fVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.v(i);
                            break;
                        } catch (RemoteException e) {
                            dog.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void h(bpf bpfVar) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    aj8 aj8Var = a.s;
                    v54 v54Var = aj8Var.a;
                    int i = aj8Var.b;
                    i9a i9aVar = aj8Var.c;
                    si8 si8Var = aj8Var.d;
                    si8 si8Var2 = aj8Var.e;
                    int i2 = aj8Var.f;
                    di8 di8Var = aj8Var.g;
                    int i3 = aj8Var.h;
                    boolean z = aj8Var.i;
                    dze dzeVar = aj8Var.j;
                    int i4 = aj8Var.k;
                    xu6 xu6Var = aj8Var.m;
                    float f = aj8Var.n;
                    float f2 = aj8Var.o;
                    int i5 = aj8Var.p;
                    h10 h10Var = aj8Var.q;
                    t33 t33Var = aj8Var.r;
                    of3 of3Var = aj8Var.s;
                    int i6 = aj8Var.t;
                    boolean z2 = aj8Var.u;
                    boolean z3 = aj8Var.v;
                    int i7 = aj8Var.w;
                    boolean z4 = aj8Var.x;
                    boolean z5 = aj8Var.y;
                    int i8 = aj8Var.z;
                    int i9 = aj8Var.A;
                    xu6 xu6Var2 = aj8Var.B;
                    long j = aj8Var.C;
                    long j2 = aj8Var.D;
                    long j3 = aj8Var.E;
                    w8f w8fVar = aj8Var.F;
                    u8f u8fVar = aj8Var.G;
                    d7i.q(dzeVar.p() || i9aVar.a.b < dzeVar.o());
                    a.s = new aj8(v54Var, i, i9aVar, si8Var, si8Var2, i2, di8Var, i3, z, bpfVar, dzeVar, i4, xu6Var, f, f2, h10Var, i5, t33Var, of3Var, i6, z2, z3, i7, i8, i9, z4, z5, xu6Var2, j, j2, j3, w8fVar, u8fVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        break;
                    } catch (RemoteException e) {
                        dog.e("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void i(int i) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    if (((ej8) ((WeakReference) this.c).get()) != null) {
                        aj8 aj8Var = a.s;
                        a.s = aj8Var.b(aj8Var.w, i, aj8Var.v);
                        a.c.a(true, true);
                        try {
                            yz6 yz6Var = (yz6) a.h.l.e;
                            gz6 gz6Var = yz6Var.j;
                            gz6Var.t();
                            yz6Var.q0(gz6Var.t);
                            break;
                        } catch (RemoteException e) {
                            dog.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void j(boolean z) {
        byte b = this.a;
    }

    @Override // ri8
    public final void k(qi8 qi8Var) {
        byte b = this.a;
    }

    @Override // ri8
    public final void l(boolean z) {
        byte b = this.a;
    }

    @Override // ri8
    public final void m(int i) {
        byte b = this.a;
    }

    @Override // ri8
    public final void n(h10 h10Var) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    if (((ej8) ((WeakReference) this.c).get()) != null) {
                        aj8 aj8Var = a.s;
                        v54 v54Var = aj8Var.a;
                        int i = aj8Var.b;
                        i9a i9aVar = aj8Var.c;
                        si8 si8Var = aj8Var.d;
                        si8 si8Var2 = aj8Var.e;
                        int i2 = aj8Var.f;
                        di8 di8Var = aj8Var.g;
                        int i3 = aj8Var.h;
                        boolean z = aj8Var.i;
                        dze dzeVar = aj8Var.j;
                        int i4 = aj8Var.k;
                        bpf bpfVar = aj8Var.l;
                        xu6 xu6Var = aj8Var.m;
                        float f = aj8Var.n;
                        float f2 = aj8Var.o;
                        int i5 = aj8Var.p;
                        t33 t33Var = aj8Var.r;
                        of3 of3Var = aj8Var.s;
                        int i6 = aj8Var.t;
                        boolean z2 = aj8Var.u;
                        boolean z3 = aj8Var.v;
                        int i7 = aj8Var.w;
                        boolean z4 = aj8Var.x;
                        boolean z5 = aj8Var.y;
                        int i8 = aj8Var.z;
                        int i9 = aj8Var.A;
                        xu6 xu6Var2 = aj8Var.B;
                        long j = aj8Var.C;
                        long j2 = aj8Var.D;
                        long j3 = aj8Var.E;
                        w8f w8fVar = aj8Var.F;
                        u8f u8fVar = aj8Var.G;
                        d7i.q(dzeVar.p() || i9aVar.a.b < dzeVar.o());
                        a.s = new aj8(v54Var, i, i9aVar, si8Var, si8Var2, i2, di8Var, i3, z, bpfVar, dzeVar, i4, xu6Var, f, f2, h10Var, i5, t33Var, of3Var, i6, z2, z3, i7, i8, i9, z4, z5, xu6Var2, j, j2, j3, w8fVar, u8fVar);
                        a.c.a(true, true);
                        try {
                            yz6 yz6Var = (yz6) a.h.l.e;
                            gz6 gz6Var = yz6Var.j;
                            gz6Var.t();
                            gz6Var.t.H().getClass();
                            ((ny6) yz6Var.p.b).a.setPlaybackToLocal(h10Var.b());
                            break;
                        } catch (RemoteException e) {
                            dog.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void o(u8f u8fVar) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    if (((ej8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.d(u8fVar);
                        a.c.a(true, true);
                        a.d(new ld6(u8fVar, (byte) 21));
                        break;
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    qg2 qg2Var = a.g.b;
                    xp5 s = qg2Var.s();
                    for (int i = 0; i < s.size(); i++) {
                        ey6 ey6Var = (ey6) s.get(i);
                        qg2Var.P();
                        a.c(ey6Var, new ld6((byte) 20));
                    }
                    break;
                }
                break;
        }
    }

    @Override // ri8
    public final void p(boolean z) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    if (((ej8) ((WeakReference) this.c).get()) != null) {
                        aj8 aj8Var = a.s;
                        v54 v54Var = aj8Var.a;
                        int i = aj8Var.b;
                        i9a i9aVar = aj8Var.c;
                        si8 si8Var = aj8Var.d;
                        si8 si8Var2 = aj8Var.e;
                        int i2 = aj8Var.f;
                        di8 di8Var = aj8Var.g;
                        int i3 = aj8Var.h;
                        boolean z2 = aj8Var.i;
                        dze dzeVar = aj8Var.j;
                        int i4 = aj8Var.k;
                        bpf bpfVar = aj8Var.l;
                        xu6 xu6Var = aj8Var.m;
                        float f = aj8Var.n;
                        float f2 = aj8Var.o;
                        int i5 = aj8Var.p;
                        h10 h10Var = aj8Var.q;
                        t33 t33Var = aj8Var.r;
                        of3 of3Var = aj8Var.s;
                        int i6 = aj8Var.t;
                        boolean z3 = aj8Var.u;
                        boolean z4 = aj8Var.v;
                        int i7 = aj8Var.w;
                        boolean z5 = aj8Var.x;
                        int i8 = aj8Var.z;
                        int i9 = aj8Var.A;
                        xu6 xu6Var2 = aj8Var.B;
                        long j = aj8Var.C;
                        long j2 = aj8Var.D;
                        long j3 = aj8Var.E;
                        w8f w8fVar = aj8Var.F;
                        u8f u8fVar = aj8Var.G;
                        d7i.q(dzeVar.p() || i9aVar.a.b < dzeVar.o());
                        a.s = new aj8(v54Var, i, i9aVar, si8Var, si8Var2, i2, di8Var, i3, z2, bpfVar, dzeVar, i4, xu6Var, f, f2, h10Var, i5, t33Var, of3Var, i6, z3, z4, i7, i8, i9, z5, z, xu6Var2, j, j2, j3, w8fVar, u8fVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                        } catch (RemoteException e) {
                            dog.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        break;
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void q(int i, boolean z) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    if (((ej8) ((WeakReference) this.c).get()) != null) {
                        aj8 aj8Var = a.s;
                        a.s = aj8Var.b(i, aj8Var.z, z);
                        a.c.a(true, true);
                        try {
                            yz6 yz6Var = (yz6) a.h.l.e;
                            gz6 gz6Var = yz6Var.j;
                            gz6Var.t();
                            yz6Var.q0(gz6Var.t);
                            break;
                        } catch (RemoteException e) {
                            dog.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void r(float f) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    aj8 aj8Var = a.s;
                    v54 v54Var = aj8Var.a;
                    int i = aj8Var.b;
                    i9a i9aVar = aj8Var.c;
                    si8 si8Var = aj8Var.d;
                    si8 si8Var2 = aj8Var.e;
                    int i2 = aj8Var.f;
                    di8 di8Var = aj8Var.g;
                    int i3 = aj8Var.h;
                    boolean z = aj8Var.i;
                    dze dzeVar = aj8Var.j;
                    int i4 = aj8Var.k;
                    bpf bpfVar = aj8Var.l;
                    xu6 xu6Var = aj8Var.m;
                    float f2 = aj8Var.n;
                    int i5 = aj8Var.p;
                    h10 h10Var = aj8Var.q;
                    t33 t33Var = aj8Var.r;
                    of3 of3Var = aj8Var.s;
                    int i6 = aj8Var.t;
                    boolean z2 = aj8Var.u;
                    boolean z3 = aj8Var.v;
                    int i7 = aj8Var.w;
                    boolean z4 = aj8Var.x;
                    boolean z5 = aj8Var.y;
                    int i8 = aj8Var.z;
                    int i9 = aj8Var.A;
                    xu6 xu6Var2 = aj8Var.B;
                    long j = aj8Var.C;
                    long j2 = aj8Var.D;
                    long j3 = aj8Var.E;
                    w8f w8fVar = aj8Var.F;
                    u8f u8fVar = aj8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    d7i.q(dzeVar.p() || i9aVar.a.b < dzeVar.o());
                    a.s = new aj8(v54Var, i, i9aVar, si8Var, si8Var2, i2, di8Var, i3, z, bpfVar, dzeVar, i4, xu6Var, f, f2, h10Var, i5, t33Var, of3Var, i6, z2, z3, i7, i8, i9, z4, z5, xu6Var2, j, j2, j3, w8fVar, u8fVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        break;
                    } catch (RemoteException e) {
                        dog.e("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void s(int i, pu6 pu6Var) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    if (((ej8) ((WeakReference) this.c).get()) != null) {
                        aj8 aj8Var = a.s;
                        v54 v54Var = aj8Var.a;
                        i9a i9aVar = aj8Var.c;
                        si8 si8Var = aj8Var.d;
                        si8 si8Var2 = aj8Var.e;
                        int i2 = aj8Var.f;
                        di8 di8Var = aj8Var.g;
                        int i3 = aj8Var.h;
                        boolean z = aj8Var.i;
                        dze dzeVar = aj8Var.j;
                        int i4 = aj8Var.k;
                        bpf bpfVar = aj8Var.l;
                        xu6 xu6Var = aj8Var.m;
                        float f = aj8Var.n;
                        float f2 = aj8Var.o;
                        int i5 = aj8Var.p;
                        h10 h10Var = aj8Var.q;
                        t33 t33Var = aj8Var.r;
                        of3 of3Var = aj8Var.s;
                        int i6 = aj8Var.t;
                        boolean z2 = aj8Var.u;
                        boolean z3 = aj8Var.v;
                        int i7 = aj8Var.w;
                        boolean z4 = aj8Var.x;
                        boolean z5 = aj8Var.y;
                        int i8 = aj8Var.z;
                        int i9 = aj8Var.A;
                        xu6 xu6Var2 = aj8Var.B;
                        long j = aj8Var.C;
                        long j2 = aj8Var.D;
                        long j3 = aj8Var.E;
                        w8f w8fVar = aj8Var.F;
                        u8f u8fVar = aj8Var.G;
                        d7i.q(dzeVar.p() || i9aVar.a.b < dzeVar.o());
                        a.s = new aj8(v54Var, i, i9aVar, si8Var, si8Var2, i2, di8Var, i3, z, bpfVar, dzeVar, i4, xu6Var, f, f2, h10Var, i5, t33Var, of3Var, i6, z2, z3, i7, i8, i9, z4, z5, xu6Var2, j, j2, j3, w8fVar, u8fVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.r(pu6Var);
                            break;
                        } catch (RemoteException e) {
                            dog.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void t(int i) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    ej8 ej8Var = (ej8) ((WeakReference) this.c).get();
                    if (ej8Var != null) {
                        aj8 aj8Var = a.s;
                        v54 U = ej8Var.U();
                        int i2 = aj8Var.b;
                        i9a i9aVar = aj8Var.c;
                        si8 si8Var = aj8Var.d;
                        si8 si8Var2 = aj8Var.e;
                        int i3 = aj8Var.f;
                        di8 di8Var = aj8Var.g;
                        int i4 = aj8Var.h;
                        boolean z = aj8Var.i;
                        dze dzeVar = aj8Var.j;
                        int i5 = aj8Var.k;
                        bpf bpfVar = aj8Var.l;
                        xu6 xu6Var = aj8Var.m;
                        float f = aj8Var.n;
                        float f2 = aj8Var.o;
                        int i6 = aj8Var.p;
                        h10 h10Var = aj8Var.q;
                        t33 t33Var = aj8Var.r;
                        of3 of3Var = aj8Var.s;
                        int i7 = aj8Var.t;
                        boolean z2 = aj8Var.u;
                        boolean z3 = aj8Var.v;
                        int i8 = aj8Var.w;
                        boolean z4 = aj8Var.y;
                        int i9 = aj8Var.z;
                        xu6 xu6Var2 = aj8Var.B;
                        long j = aj8Var.C;
                        long j2 = aj8Var.D;
                        long j3 = aj8Var.E;
                        w8f w8fVar = aj8Var.F;
                        u8f u8fVar = aj8Var.G;
                        boolean z5 = false;
                        if (i == 3 && z3 && i9 == 0) {
                            z5 = true;
                        }
                        d7i.q(dzeVar.p() || i9aVar.a.b < dzeVar.o());
                        a.s = new aj8(U, i2, i9aVar, si8Var, si8Var2, i3, di8Var, i4, z, bpfVar, dzeVar, i5, xu6Var, f, f2, h10Var, i6, t33Var, of3Var, i7, z2, z3, i8, i9, i, z5, z4, xu6Var2, j, j2, j3, w8fVar, u8fVar);
                        a.c.a(true, true);
                        try {
                            w80 w80Var = a.h.l;
                            ej8Var.U();
                            yz6 yz6Var = (yz6) w80Var.e;
                            gz6 gz6Var = yz6Var.j;
                            gz6Var.t();
                            yz6Var.q0(gz6Var.t);
                            break;
                        } catch (RemoteException e) {
                            dog.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void v(boolean z) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    if (((ej8) ((WeakReference) this.c).get()) != null) {
                        aj8 aj8Var = a.s;
                        v54 v54Var = aj8Var.a;
                        int i = aj8Var.b;
                        i9a i9aVar = aj8Var.c;
                        si8 si8Var = aj8Var.d;
                        si8 si8Var2 = aj8Var.e;
                        int i2 = aj8Var.f;
                        di8 di8Var = aj8Var.g;
                        int i3 = aj8Var.h;
                        dze dzeVar = aj8Var.j;
                        int i4 = aj8Var.k;
                        bpf bpfVar = aj8Var.l;
                        xu6 xu6Var = aj8Var.m;
                        float f = aj8Var.n;
                        float f2 = aj8Var.o;
                        int i5 = aj8Var.p;
                        h10 h10Var = aj8Var.q;
                        t33 t33Var = aj8Var.r;
                        of3 of3Var = aj8Var.s;
                        int i6 = aj8Var.t;
                        boolean z2 = aj8Var.u;
                        boolean z3 = aj8Var.v;
                        int i7 = aj8Var.w;
                        boolean z4 = aj8Var.x;
                        boolean z5 = aj8Var.y;
                        int i8 = aj8Var.z;
                        int i9 = aj8Var.A;
                        xu6 xu6Var2 = aj8Var.B;
                        long j = aj8Var.C;
                        long j2 = aj8Var.D;
                        long j3 = aj8Var.E;
                        w8f w8fVar = aj8Var.F;
                        u8f u8fVar = aj8Var.G;
                        d7i.q(dzeVar.p() || i9aVar.a.b < dzeVar.o());
                        a.s = new aj8(v54Var, i, i9aVar, si8Var, si8Var2, i2, di8Var, i3, z, bpfVar, dzeVar, i4, xu6Var, f, f2, h10Var, i5, t33Var, of3Var, i6, z2, z3, i7, i8, i9, z4, z5, xu6Var2, j, j2, j3, w8fVar, u8fVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.w(z);
                            break;
                        } catch (RemoteException e) {
                            dog.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void x(t33 t33Var) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                gz6 a = a();
                if (a != null) {
                    a.t();
                    if (((ej8) ((WeakReference) this.c).get()) != null) {
                        aj8 aj8Var = a.s;
                        v54 v54Var = aj8Var.a;
                        int i = aj8Var.b;
                        i9a i9aVar = aj8Var.c;
                        si8 si8Var = aj8Var.d;
                        si8 si8Var2 = aj8Var.e;
                        int i2 = aj8Var.f;
                        di8 di8Var = aj8Var.g;
                        int i3 = aj8Var.h;
                        boolean z = aj8Var.i;
                        dze dzeVar = aj8Var.j;
                        int i4 = aj8Var.k;
                        bpf bpfVar = aj8Var.l;
                        xu6 xu6Var = aj8Var.m;
                        float f = aj8Var.n;
                        float f2 = aj8Var.o;
                        int i5 = aj8Var.p;
                        h10 h10Var = aj8Var.q;
                        of3 of3Var = aj8Var.s;
                        int i6 = aj8Var.t;
                        boolean z2 = aj8Var.u;
                        boolean z3 = aj8Var.v;
                        int i7 = aj8Var.w;
                        boolean z4 = aj8Var.x;
                        boolean z5 = aj8Var.y;
                        int i8 = aj8Var.z;
                        int i9 = aj8Var.A;
                        xu6 xu6Var2 = aj8Var.B;
                        long j = aj8Var.C;
                        long j2 = aj8Var.D;
                        long j3 = aj8Var.E;
                        w8f w8fVar = aj8Var.F;
                        u8f u8fVar = aj8Var.G;
                        d7i.q(dzeVar.p() || i9aVar.a.b < dzeVar.o());
                        a.s = new aj8(v54Var, i, i9aVar, si8Var, si8Var2, i2, di8Var, i3, z, bpfVar, dzeVar, i4, xu6Var, f, f2, h10Var, i5, t33Var, of3Var, i6, z2, z3, i7, i8, i9, z4, z5, xu6Var2, j, j2, j3, w8fVar, u8fVar);
                        a.c.a(true, true);
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
    @Override // ri8
    public final void z(w8f w8fVar) {
        byte b = this.a;
        Object obj = this.c;
        boolean z = false;
        switch (b) {
            case 0:
                oa0 oa0Var = (oa0) obj;
                qy qyVar = (qy) this.b;
                try {
                    ?? a = w8fVar.a(1);
                    int i = a;
                    if (w8fVar.a(2)) {
                        i = a + 1;
                    }
                    for (int i2 = 0; i2 < w8fVar.a.size(); i2++) {
                        int i3 = ((v8f) w8fVar.a.get(i2)).b.c;
                        if (i3 != 1 && i3 != 2) {
                            qm8.q(i3, "Unsupported track type: ", "ExoPlayerAssetLoader");
                        }
                    }
                    if (i > 0) {
                        qyVar.c(i);
                        ((m64) oa0Var.f).V(true);
                        break;
                    } else {
                        String a2 = nei.a((Context) oa0Var.c, ((iv3) oa0Var.d).a);
                        if (a2 != null && ch7.k(a2)) {
                            z = true;
                        }
                        qyVar.a(j74.a(1001, new IllegalStateException(z ? "The asset loader has no audio or video track to output. Try setting an image duration on input image MediaItems." : "The asset loader has no audio or video track to output.")));
                        break;
                    }
                } catch (RuntimeException e) {
                    qyVar.a(j74.a(1000, e));
                    return;
                }
                break;
            case 1:
                break;
            default:
                gz6 a3 = a();
                if (a3 != null) {
                    a3.t();
                    if (((ej8) ((WeakReference) obj).get()) != null) {
                        a3.s = a3.s.a(w8fVar);
                        a3.c.a(true, false);
                        a3.d(new ld6(w8fVar, (byte) 19));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ z54(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    private final void C0() {
    }

    private final void D0() {
    }

    private final void A0(int i) {
    }

    private final void B0(int i) {
    }

    private final void E0(int i) {
    }

    private final void F0(int i) {
    }

    private final void G0(boolean z) {
    }

    private final void H(da9 da9Var) {
    }

    private final void H0(boolean z) {
    }

    private final void I0(boolean z) {
    }

    private final void J(t33 t33Var) {
    }

    private final void J0(boolean z) {
    }

    private final void K0(boolean z) {
    }

    private final void O(da9 da9Var) {
    }

    private final void O0(u8f u8fVar) {
    }

    private final void P0(u8f u8fVar) {
    }

    private final void Q(da9 da9Var) {
    }

    private final void Q0(w8f w8fVar) {
    }

    private final void R(qi8 qi8Var) {
    }

    private final void R0(bpf bpfVar) {
    }

    private final void S(qi8 qi8Var) {
    }

    private final void S0(bpf bpfVar) {
    }

    private final void T(qi8 qi8Var) {
    }

    private final void T0(float f) {
    }

    private final void U(boolean z) {
    }

    private final void U0(float f) {
    }

    private final void V(boolean z) {
    }

    private final void W(boolean z) {
    }

    private final void X(boolean z) {
    }

    private final void Y(boolean z) {
    }

    private final void Z(boolean z) {
    }

    private final void b(h10 h10Var) {
    }

    private final void c(h10 h10Var) {
    }

    private final void c0(xu6 xu6Var) {
    }

    private final void d0(xu6 xu6Var) {
    }

    private final void e(int i) {
    }

    private final void e0(tg7 tg7Var) {
    }

    private final void f(int i) {
    }

    private final void f0(tg7 tg7Var) {
    }

    private final void g0(tg7 tg7Var) {
    }

    private final void j0(di8 di8Var) {
    }

    private final void k0(di8 di8Var) {
    }

    private final void l0(int i) {
    }

    private final void m0(int i) {
    }

    private final void n0(int i) {
    }

    private final void o0(int i) {
    }

    private final void p0(v54 v54Var) {
    }

    private final void q0(v54 v54Var) {
    }

    private final void r0(v54 v54Var) {
    }

    private final void s0(v54 v54Var) {
    }

    private final void u(pi8 pi8Var) {
    }

    private final void w(pi8 pi8Var) {
    }

    private final void w0(xu6 xu6Var) {
    }

    private final void x0(xu6 xu6Var) {
    }

    private final void y(t33 t33Var) {
    }

    private final void y0(int i) {
    }

    private final void L0(int i, int i2) {
    }

    private final void M0(int i, int i2) {
    }

    private final void N0(dze dzeVar, int i) {
    }

    private final void a0(int i, pu6 pu6Var) {
    }

    private final void b0(int i, pu6 pu6Var) {
    }

    private final void h0(int i, boolean z) {
    }

    private final void i0(int i, boolean z) {
    }

    private final void t0(int i, boolean z) {
    }

    private final void u0(int i, boolean z) {
    }

    private final void v0(int i, boolean z) {
    }

    private final void z0(int i, si8 si8Var, si8 si8Var2) {
    }
}
