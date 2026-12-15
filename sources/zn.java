// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jo b;

    public /* synthetic */ zn(jo joVar, byte b) {
        this.a = b;
        this.b = joVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jo joVar = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = joVar.f;
                if (charSequence != null) {
                    joVar.c(charSequence, joVar.h, true);
                    joVar.f = null;
                    joVar.h = false;
                    break;
                }
                break;
            default:
                joVar.requestLayout();
                break;
        }
    }
}
