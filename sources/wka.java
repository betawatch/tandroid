// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xka b;

    public /* synthetic */ wka(xka xkaVar, byte b) {
        this.a = b;
        this.b = xkaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        xka xkaVar = this.b;
        switch (b) {
            case 0:
                String str2 = xkaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = fj6.M0(2131751028, null) + "\n" + xkaVar.b.text;
                } else {
                    str = fj6.M0(2131754704, null);
                }
                qk.r0(xkaVar.c, fj6.M0(2131753848, null), str, null);
                break;
            default:
                qk.r0(xkaVar.c, fj6.M0(2131753848, null), fj6.M0(2131751028, null), null);
                break;
        }
    }
}
