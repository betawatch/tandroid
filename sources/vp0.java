// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vp0 extends q1e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vp0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // q1e
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                xp0 xp0Var = (xp0) obj;
                lg2 lg2Var = xp0Var.j;
                if (lg2Var != null) {
                    xp0Var.j = null;
                    lg2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((v58) obj).o(true);
                break;
        }
    }

    @Override // q1e
    public final void b() {
        switch (this.a) {
            case 0:
                if4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                if4.b("PasscodeView onAuthenticationFailed");
                ((v58) this.b).o(true);
                break;
        }
    }

    @Override // q1e
    public final void c(kk0 kk0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if4.b("BotBiometry onAuthenticationSucceeded");
                xp0 xp0Var = (xp0) obj;
                lg2 lg2Var = xp0Var.j;
                if (lg2Var != null) {
                    xp0Var.j = null;
                    lg2Var.a(Boolean.TRUE, kk0Var);
                    break;
                }
                break;
            default:
                if4.b("PasscodeView onAuthenticationSucceeded");
                ((v58) obj).n(true);
                break;
        }
    }
}
