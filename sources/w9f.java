// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class w9f implements i38, ff8, veg, zgi, xh9 {
    public static final t9h a(Object obj, Object obj2) {
        t9h t9hVar = (t9h) obj;
        t9h t9hVar2 = (t9h) obj2;
        if (!t9hVar2.isEmpty()) {
            if (!t9hVar.a) {
                if (t9hVar.isEmpty()) {
                    t9hVar = new t9h();
                } else {
                    t9h t9hVar3 = new t9h(t9hVar);
                    t9hVar3.a = true;
                    t9hVar = t9hVar3;
                }
            }
            t9hVar.c();
            if (!t9hVar2.isEmpty()) {
                t9hVar.putAll(t9hVar2);
            }
        }
        return t9hVar;
    }

    @Override // xh9
    public final void accept(Object obj, Object obj2) {
        neh nehVar = (neh) ((aji) obj).k();
        z0h z0hVar = new z0h((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = pjg.a;
        obtain.writeStrongBinder(z0hVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            nehVar.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // veg
    public final byte[] c(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // ff8
    public final /* bridge */ /* synthetic */ Object f(km9 km9Var) {
        return null;
    }
}
