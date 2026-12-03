// default package

import android.content.Context;
import android.net.Uri;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ zt(j11 j11Var, pd[] pdVarArr, int i, Uri uri, Context context, boolean z) {
        this.d = j11Var;
        this.e = pdVarArr;
        this.b = i;
        this.f = uri;
        this.g = context;
        this.c = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                ol.d3(new qt((o) obj4, tLObject, this.b, (TLRPC.WebPage) obj3, (t87) obj2, this.c, (String) obj));
                break;
            default:
                ol.d3(new qt((j11) obj4, (pd[]) obj3, tLObject, this.b, (Uri) obj2, (Context) obj, this.c));
                break;
        }
    }

    public /* synthetic */ zt(o oVar, int i, TLRPC.WebPage webPage, t87 t87Var, boolean z, String str) {
        this.d = oVar;
        this.b = i;
        this.e = webPage;
        this.f = t87Var;
        this.c = z;
        this.g = str;
    }
}
