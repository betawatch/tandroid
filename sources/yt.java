// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ow b;
    public final /* synthetic */ View c;

    public /* synthetic */ yt(ow owVar, View view) {
        this.b = owVar;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.c;
        ow owVar = this.b;
        switch (b) {
            case 0:
                view.post(new yt(owVar, view));
                break;
            default:
                owVar.J.clear();
                owVar.L.set(null);
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ yt(View view, ow owVar) {
        this.c = view;
        this.b = owVar;
    }
}
