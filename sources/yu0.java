// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yu0 implements kyc {
    public final /* synthetic */ ef a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_messages_preparedInlineMessage e;
    public final /* synthetic */ h8c f;
    public final /* synthetic */ xw0 g;
    public final /* synthetic */ o h;

    public /* synthetic */ yu0(ef efVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, h8c h8cVar, xw0 xw0Var, o oVar) {
        this.a = efVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = h8cVar;
        this.g = xw0Var;
        this.h = oVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        this.a.dismiss();
        new iv0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
