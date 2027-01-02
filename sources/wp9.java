// default package

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final /* synthetic */ zp9 a;

    public /* synthetic */ wp9(zp9 zp9Var) {
        this.a = zp9Var;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.VideoSourcesCallback
    public final void run(long j, int[] iArr) {
        zp9 zp9Var = this.a;
        if (zp9Var.S == null) {
            return;
        }
        kke kkeVar = new kke();
        kkeVar.call = zp9Var.f;
        kkeVar.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = tm6.i(iArr[i], i, 1, kkeVar.sources);
        }
        ConnectionsManager.getInstance(zp9Var.e).sendRequest(kkeVar, new r97((Object) zp9Var, (Object) iArr, j, (byte) 15));
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
