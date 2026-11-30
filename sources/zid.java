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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zid extends fx6 {
    public final /* synthetic */ byte r = 0;
    public final c4 s;

    public zid(Context context, f6e f6eVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = f6eVar;
        m();
    }

    @Override // fx6
    public final Object i(ft3 ft3Var, Context context) {
        IInterface pzeVar;
        xef xefVar;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (ft3.a(context, "com.google.android.gms.vision.dynamite.face") > ft3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = ft3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = z3f.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        pzeVar = queryLocalInterface instanceof gpe ? (gpe) queryLocalInterface : new pze(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    pzeVar = null;
                } else {
                    IBinder b3 = ft3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = z3f.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        pzeVar = queryLocalInterface2 instanceof gpe ? (gpe) queryLocalInterface2 : new pze(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    pzeVar = null;
                }
                if (pzeVar != null) {
                    ws7 ws7Var = new ws7(context);
                    f6e f6eVar = (f6e) c4Var;
                    vye.h(f6eVar);
                    pze pzeVar2 = (pze) pzeVar;
                    Parcel a = pzeVar2.a();
                    int i3 = rud.a;
                    a.writeStrongBinder(ws7Var);
                    rud.a(a, f6eVar);
                    Parcel S = pzeVar2.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        obj = queryLocalInterface3 instanceof iue ? (iue) queryLocalInterface3 : new iue(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                    }
                    S.recycle();
                    break;
                }
                break;
            default:
                IBinder b4 = ft3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    xefVar = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    xefVar = queryLocalInterface4 instanceof xef ? (xef) queryLocalInterface4 : new xef(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                }
                if (xefVar != null) {
                    ws7 ws7Var2 = new ws7(context);
                    nze nzeVar = (nze) c4Var;
                    vye.h(nzeVar);
                    Parcel a2 = xefVar.a();
                    int i4 = rud.a;
                    a2.writeStrongBinder(ws7Var2);
                    rud.a(a2, nzeVar);
                    Parcel S2 = xefVar.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        obj = queryLocalInterface5 instanceof ncf ? (ncf) queryLocalInterface5 : new ncf(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
                    }
                    S2.recycle();
                    break;
                }
                break;
        }
        return obj;
    }

    @Override // fx6
    public final void j() {
        switch (this.r) {
            case 0:
                iue iueVar = (iue) m();
                vye.h(iueVar);
                iueVar.U(iueVar.a());
                break;
            default:
                if (k()) {
                    ncf ncfVar = (ncf) m();
                    vye.h(ncfVar);
                    ncfVar.U(ncfVar.a());
                    break;
                }
                break;
        }
    }

    public final r84[] n(ByteBuffer byteBuffer, ikf ikfVar) {
        d06[] d06VarArr;
        rlf[] rlfVarArr;
        if (!k()) {
            return new r84[0];
        }
        try {
            ws7 ws7Var = new ws7(byteBuffer);
            iue iueVar = (iue) m();
            vye.h(iueVar);
            Parcel a = iueVar.a();
            int i = rud.a;
            a.writeStrongBinder(ws7Var);
            rud.a(a, ikfVar);
            Parcel S = iueVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            r84[] r84VarArr = new r84[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    d06VarArr = new d06[0];
                } else {
                    d06[] d06VarArr2 = new d06[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        d06VarArr2[i4] = new d06(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    d06VarArr = d06VarArr2;
                }
                kcd[] kcdVarArr = faceParcel.E;
                if (kcdVarArr == null) {
                    rlfVarArr = new rlf[0];
                } else {
                    rlf[] rlfVarArr2 = new rlf[kcdVarArr.length];
                    for (int i5 = 0; i5 < kcdVarArr.length; i5++) {
                        PointF[] pointFArr = kcdVarArr[i5].a;
                        rlfVarArr2[i5] = new rlf((byte) 15);
                    }
                    rlfVarArr = rlfVarArr2;
                }
                r84VarArr[i2] = new r84(i3, d06VarArr, rlfVarArr);
            }
            return r84VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new r84[0];
        }
    }

    public zid(Context context, nze nzeVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = nzeVar;
        m();
    }
}
