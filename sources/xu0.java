// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xu0 implements cxc {
    public final /* synthetic */ ef a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_messages_preparedInlineMessage e;
    public final /* synthetic */ z6c f;
    public final /* synthetic */ ww0 g;
    public final /* synthetic */ o h;

    public /* synthetic */ xu0(ef efVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, z6c z6cVar, ww0 ww0Var, o oVar) {
        this.a = efVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = z6cVar;
        this.g = ww0Var;
        this.h = oVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        this.a.dismiss();
        new hv0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
