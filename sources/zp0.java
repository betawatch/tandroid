// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class zp0 extends i7e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zp0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // i7e
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zf4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                bq0 bq0Var = (bq0) obj;
                xg2 xg2Var = bq0Var.j;
                if (xg2Var != null) {
                    bq0Var.j = null;
                    xg2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                zf4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((n98) obj).o(true);
                break;
        }
    }

    @Override // i7e
    public final void b() {
        switch (this.a) {
            case 0:
                zf4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                zf4.b("PasscodeView onAuthenticationFailed");
                ((n98) this.b).o(true);
                break;
        }
    }

    @Override // i7e
    public final void c(pk0 pk0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zf4.b("BotBiometry onAuthenticationSucceeded");
                bq0 bq0Var = (bq0) obj;
                xg2 xg2Var = bq0Var.j;
                if (xg2Var != null) {
                    bq0Var.j = null;
                    xg2Var.a(Boolean.TRUE, pk0Var);
                    break;
                }
                break;
            default:
                zf4.b("PasscodeView onAuthenticationSucceeded");
                ((n98) obj).n(true);
                break;
        }
    }
}
