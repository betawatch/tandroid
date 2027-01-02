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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wog extends ix6 {
    public final /* synthetic */ byte r = 1;
    public final e4 s;

    public wog(Context context, xbh xbhVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = xbhVar;
        m();
    }

    @Override // ix6
    public final Object i(lt3 lt3Var, Context context) {
        IInterface d5iVar;
        kki kkiVar;
        byte b = this.r;
        e4 e4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (lt3.a(context, "com.google.android.gms.vision.dynamite.face") > lt3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = lt3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = o9i.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        d5iVar = queryLocalInterface instanceof uuh ? (uuh) queryLocalInterface : new d5i(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    d5iVar = null;
                } else {
                    IBinder b3 = lt3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = o9i.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        d5iVar = queryLocalInterface2 instanceof uuh ? (uuh) queryLocalInterface2 : new d5i(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    d5iVar = null;
                }
                if (d5iVar != null) {
                    xt7 xt7Var = new xt7(context);
                    xbh xbhVar = (xbh) e4Var;
                    c7i.h(xbhVar);
                    d5i d5iVar2 = (d5i) d5iVar;
                    Parcel a = d5iVar2.a();
                    int i3 = j0h.a;
                    a.writeStrongBinder(xt7Var);
                    j0h.a(a, xbhVar);
                    Parcel S = d5iVar2.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        obj = queryLocalInterface3 instanceof wzh ? (wzh) queryLocalInterface3 : new wzh(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                    }
                    S.recycle();
                    break;
                }
                break;
            default:
                IBinder b4 = lt3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    kkiVar = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    kkiVar = queryLocalInterface4 instanceof kki ? (kki) queryLocalInterface4 : new kki(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                }
                if (kkiVar != null) {
                    xt7 xt7Var2 = new xt7(context);
                    b5i b5iVar = (b5i) e4Var;
                    c7i.h(b5iVar);
                    Parcel a2 = kkiVar.a();
                    int i4 = j0h.a;
                    a2.writeStrongBinder(xt7Var2);
                    j0h.a(a2, b5iVar);
                    Parcel S2 = kkiVar.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        obj = queryLocalInterface5 instanceof bii ? (bii) queryLocalInterface5 : new bii(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
                    }
                    S2.recycle();
                    break;
                }
                break;
        }
        return obj;
    }

    @Override // ix6
    public final void j() {
        switch (this.r) {
            case 0:
                wzh wzhVar = (wzh) m();
                c7i.h(wzhVar);
                wzhVar.U(wzhVar.a());
                break;
            default:
                if (k()) {
                    bii biiVar = (bii) m();
                    c7i.h(biiVar);
                    biiVar.U(biiVar.a());
                    break;
                }
                break;
        }
    }

    public final i84[] n(ByteBuffer byteBuffer, tpi tpiVar) {
        l06[] l06VarArr;
        kci[] kciVarArr;
        if (!k()) {
            return new i84[0];
        }
        try {
            xt7 xt7Var = new xt7(byteBuffer);
            wzh wzhVar = (wzh) m();
            c7i.h(wzhVar);
            Parcel a = wzhVar.a();
            int i = j0h.a;
            a.writeStrongBinder(xt7Var);
            j0h.a(a, tpiVar);
            Parcel S = wzhVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            i84[] i84VarArr = new i84[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    l06VarArr = new l06[0];
                } else {
                    l06[] l06VarArr2 = new l06[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        l06VarArr2[i4] = new l06(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    l06VarArr = l06VarArr2;
                }
                kig[] kigVarArr = faceParcel.H;
                if (kigVarArr == null) {
                    kciVarArr = new kci[0];
                } else {
                    kci[] kciVarArr2 = new kci[kigVarArr.length];
                    for (int i5 = 0; i5 < kigVarArr.length; i5++) {
                        PointF[] pointFArr = kigVarArr[i5].a;
                        kciVarArr2[i5] = new kci((byte) 16);
                    }
                    kciVarArr = kciVarArr2;
                }
                i84VarArr[i2] = new i84(i3, l06VarArr, kciVarArr);
            }
            return i84VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new i84[0];
        }
    }

    public wog(Context context, b5i b5iVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = b5iVar;
        m();
    }
}
