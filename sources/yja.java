// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zja b;

    public /* synthetic */ yja(zja zjaVar, byte b) {
        this.a = b;
        this.b = zjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        zja zjaVar = this.b;
        switch (b) {
            case 0:
                String str2 = zjaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = fi6.M0(2131751064, null) + "\n" + zjaVar.b.text;
                } else {
                    str = fi6.M0(2131754704, null);
                }
                dk.r0(zjaVar.c, fi6.M0(2131753880, null), str, null);
                break;
            default:
                dk.r0(zjaVar.c, fi6.M0(2131753880, null), fi6.M0(2131751064, null), null);
                break;
        }
    }
}
