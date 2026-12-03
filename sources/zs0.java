// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zs0 implements pic {
    public final /* synthetic */ pd a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_messages_preparedInlineMessage e;
    public final /* synthetic */ rtb f;
    public final /* synthetic */ zu0 g;
    public final /* synthetic */ p h;

    public /* synthetic */ zs0(pd pdVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, rtb rtbVar, zu0 zu0Var, p pVar) {
        this.a = pdVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = rtbVar;
        this.g = zu0Var;
        this.h = pVar;
    }

    @Override // pic
    public final void a(Object obj) {
        this.a.dismiss();
        new jt0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
