// default package

import android.content.Context;
import android.graphics.PointF;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vlf extends q87 {
    public final /* synthetic */ byte r = 0;
    public final c4 s;

    public vlf(Context context, a9g a9gVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = a9gVar;
        m();
    }

    @Override // q87
    public final Object i(kz3 kz3Var, Context context) {
        IInterface g2hVar;
        nhh nhhVar;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (kz3.a(context, "com.google.android.gms.vision.dynamite.face") > kz3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = kz3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = q6h.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        g2hVar = queryLocalInterface instanceof xrg ? (xrg) queryLocalInterface : new g2h(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    g2hVar = null;
                } else {
                    IBinder b3 = kz3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = q6h.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        g2hVar = queryLocalInterface2 instanceof xrg ? (xrg) queryLocalInterface2 : new g2h(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    g2hVar = null;
                }
                if (g2hVar != null) {
                    h68 h68Var = new h68(context);
                    a9g a9gVar = (a9g) c4Var;
                    t2h.h(a9gVar);
                    g2h g2hVar2 = (g2h) g2hVar;
                    Parcel a = g2hVar2.a();
                    int i3 = mxf.a;
                    a.writeStrongBinder(h68Var);
                    mxf.a(a, a9gVar);
                    Parcel S = g2hVar2.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        obj = queryLocalInterface3 instanceof zwg ? (zwg) queryLocalInterface3 : new zwg(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                    }
                    S.recycle();
                    break;
                }
                break;
            default:
                IBinder b4 = kz3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    nhhVar = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    nhhVar = queryLocalInterface4 instanceof nhh ? (nhh) queryLocalInterface4 : new nhh(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                }
                if (nhhVar != null) {
                    h68 h68Var2 = new h68(context);
                    e2h e2hVar = (e2h) c4Var;
                    t2h.h(e2hVar);
                    Parcel a2 = nhhVar.a();
                    int i4 = mxf.a;
                    a2.writeStrongBinder(h68Var2);
                    mxf.a(a2, e2hVar);
                    Parcel S2 = nhhVar.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        obj = queryLocalInterface5 instanceof efh ? (efh) queryLocalInterface5 : new efh(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
                    }
                    S2.recycle();
                    break;
                }
                break;
        }
        return obj;
    }

    @Override // q87
    public final void j() {
        switch (this.r) {
            case 0:
                zwg zwgVar = (zwg) m();
                t2h.h(zwgVar);
                zwgVar.U(zwgVar.a());
                break;
            default:
                if (k()) {
                    efh efhVar = (efh) m();
                    t2h.h(efhVar);
                    efhVar.U(efhVar.a());
                    break;
                }
                break;
        }
    }

    public final pf4[] n(ByteBuffer byteBuffer, ymh ymhVar) {
        ub6[] ub6VarArr;
        vt7[] vt7VarArr;
        if (!k()) {
            return new pf4[0];
        }
        try {
            h68 h68Var = new h68(byteBuffer);
            zwg zwgVar = (zwg) m();
            t2h.h(zwgVar);
            Parcel a = zwgVar.a();
            int i = mxf.a;
            a.writeStrongBinder(h68Var);
            mxf.a(a, ymhVar);
            Parcel S = zwgVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            pf4[] pf4VarArr = new pf4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    ub6VarArr = new ub6[0];
                } else {
                    ub6[] ub6VarArr2 = new ub6[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        ub6VarArr2[i4] = new ub6(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    ub6VarArr = ub6VarArr2;
                }
                lff[] lffVarArr = faceParcel.H;
                if (lffVarArr == null) {
                    vt7VarArr = new vt7[0];
                } else {
                    vt7[] vt7VarArr2 = new vt7[lffVarArr.length];
                    for (int i5 = 0; i5 < lffVarArr.length; i5++) {
                        PointF[] pointFArr = lffVarArr[i5].a;
                        vt7VarArr2[i5] = new vt7();
                    }
                    vt7VarArr = vt7VarArr2;
                }
                pf4VarArr[i2] = new pf4(i3, ub6VarArr, vt7VarArr);
            }
            return pf4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new pf4[0];
        }
    }

    public vlf(Context context, e2h e2hVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = e2hVar;
        m();
    }
}
