// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xx4 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new xx4());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        p5a p5aVar = (p5a) view;
        p5aVar.setUser((TLRPC.User) tacVar.H);
        CharSequence charSequence = tacVar.n;
        if (charSequence != null) {
            p5aVar.setSubtitle(charSequence);
            p5aVar.setSubtitleColorKey(pqb.r5);
        }
        p5aVar.setOptions(tacVar.E);
        p5aVar.setDivider(z);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        p5a p5aVar = new p5a(context, false, false, kqbVar, false);
        p5aVar.setCellBackgroundVisible(false);
        return p5aVar;
    }
}
