// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wk8 implements z52 {
    public final /* synthetic */ xl8 a;

    public wk8(xl8 xl8Var) {
        this.a = xl8Var;
    }

    @Override // z52
    public final void D() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            e eVar = this.a.n0.f;
            if (eVar.getParentActivity() == null) {
                return;
            }
            eVar.getParentActivity().startActivityForResult(intent, 21);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // z52
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        k5 accountInstance;
        xl8 xl8Var = this.a;
        TL_stories.StoryItem storyItem = xl8Var.s1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = xl8Var.getAccountInstance();
        noa.U(i, xl8Var.f1, 0L, j2, 0L, accountInstance, null, null, null, null, null, null, null, null, str, null, arrayList, arrayList, null, null, null, null, storyItem, z, false);
        xl8Var.U(j2 <= 0);
    }

    @Override // z52
    public final void Y() {
    }

    @Override // z52
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
