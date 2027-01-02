// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class z5g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gv b;

    public /* synthetic */ z5g(gv gvVar, byte b) {
        this.a = b;
        this.b = gvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gv gvVar = this.b;
        switch (b) {
            case 0:
                boolean z = gvVar.d0;
                yc ycVar = gvVar.f0;
                if (!z) {
                    ycVar.clearFocus();
                    pm.x1(ycVar);
                    break;
                } else {
                    ycVar.requestFocus();
                    pm.J3(ycVar);
                    break;
                }
            default:
                gvVar.E0 = true;
                if (gvVar.getParent() != null) {
                    gvVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    gvVar.performHapticFeedback(0, 1);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
