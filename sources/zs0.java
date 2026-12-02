// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zs0 implements qic {
    public final /* synthetic */ pd a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_messages_preparedInlineMessage e;
    public final /* synthetic */ stb f;
    public final /* synthetic */ zu0 g;
    public final /* synthetic */ p h;

    public /* synthetic */ zs0(pd pdVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, stb stbVar, zu0 zu0Var, p pVar) {
        this.a = pdVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = stbVar;
        this.g = zu0Var;
        this.h = pVar;
    }

    @Override // qic
    public final void a(Object obj) {
        this.a.dismiss();
        new jt0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
