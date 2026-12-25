// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zvc implements vwc {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ z6c c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;

    public /* synthetic */ zvc(Activity activity, String str, z6c z6cVar, boolean z, int i) {
        this.a = activity;
        this.b = str;
        this.c = z6cVar;
        this.d = z;
        this.e = i;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (tL_collectibleInfo == null) {
            fwc.j(b61.Y(), tL_error == null ? null : tL_error.text);
            return;
        }
        Activity activity = this.a;
        String str = this.b;
        z6c z6cVar = this.c;
        a05 b = f05.b(activity, str, tL_collectibleInfo, z6cVar);
        if (this.d) {
            fwc.g(activity, this.e, b, str, tL_collectibleInfo, z6cVar);
        }
    }
}
