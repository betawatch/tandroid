// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class w9b {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ y9b b;
    public final Object c;
    public final m8c d;
    public Object e;

    public w9b(y9b y9bVar, z8c z8cVar) {
        this.b = y9bVar;
        this.d = z8cVar;
        w5g w5gVar = new w5g();
        w5gVar.c = z8cVar.emoji;
        w5gVar.d = (float) z8cVar.temperature_c;
        x9b x9bVar = new x9b(this, a.b, pm.p);
        this.c = x9bVar;
        x9bVar.setMaxWidth(pm.q.x);
        x9bVar.setIsVideo(false);
        x9bVar.d(yhf.w0, w5gVar.c);
        x9bVar.setText(w5gVar.a());
        x9bVar.e(3, z8cVar.color);
        x9bVar.f();
    }

    public final void a(boolean z) {
        switch (this.a) {
            case 0:
                ((x49) this.e).b(z);
                break;
            default:
                x9b x9bVar = (x9b) this.c;
                if (!z) {
                    x9bVar.O = false;
                    x9bVar.r.J();
                    x9bVar.s.J();
                    break;
                } else {
                    x9bVar.O = true;
                    if (!x9bVar.P) {
                        x9bVar.r.H();
                        break;
                    } else {
                        x9bVar.s.H();
                        break;
                    }
                }
        }
    }

    public w9b(y9b y9bVar, w8c w8cVar) {
        this.b = y9bVar;
        l7b l7bVar = new l7b(null);
        this.c = l7bVar;
        x49 x49Var = new x49(null);
        this.e = x49Var;
        this.d = w8cVar;
        if (w8cVar.flipped) {
            l7bVar.b(true, false);
        }
        if (w8cVar.dark) {
            l7bVar.a();
        }
        x49Var.i = true;
        x49Var.e(a69.e(w8cVar.reaction));
    }
}
