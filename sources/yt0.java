// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt0 implements yvc {
    public final /* synthetic */ ee a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_messages_preparedInlineMessage e;
    public final /* synthetic */ f6c f;
    public final /* synthetic */ yv0 g;
    public final /* synthetic */ o h;

    public /* synthetic */ yt0(ee eeVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, f6c f6cVar, yv0 yv0Var, o oVar) {
        this.a = eeVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = f6cVar;
        this.g = yv0Var;
        this.h = oVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        this.a.dismiss();
        new iu0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
