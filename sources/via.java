// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class via implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wia b;

    public /* synthetic */ via(wia wiaVar, byte b) {
        this.a = b;
        this.b = wiaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        wia wiaVar = this.b;
        switch (b) {
            case 0:
                String str2 = wiaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = kh6.M0(2131751063, null) + "\n" + wiaVar.b.text;
                } else {
                    str = kh6.M0(2131754704, null);
                }
                dk.r0(wiaVar.c, kh6.M0(2131753879, null), str, null);
                break;
            default:
                dk.r0(wiaVar.c, kh6.M0(2131753879, null), kh6.M0(2131751063, null), null);
                break;
        }
    }
}
