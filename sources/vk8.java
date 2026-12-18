// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vk8 implements x32 {
    public final /* synthetic */ xl8 a;

    public vk8(xl8 xl8Var) {
        this.a = xl8Var;
    }

    @Override // x32
    public final boolean F() {
        return this.a.A0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // x32
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        k5 accountInstance;
        boolean z5;
        String str;
        xl8 xl8Var = this.a;
        if (!xl8Var.n0.q0 || (storyItem = xl8Var.s1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || xl8Var.m2.s1.getSelectedPhotos().isEmpty())) {
            f61 f61Var = xl8Var.m2;
            if (f61Var != null) {
                f61Var.X(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            xl8Var.m2.V(true);
        }
        HashMap<Object, Object> selectedPhotos = xl8Var.m2.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = xl8Var.m2.s1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ?? r6 = 0;
        int i4 = 0;
        while (i4 < Math.ceil(selectedPhotos.size() / 10.0f)) {
            int i5 = i4 * 10;
            int min = Math.min(10, selectedPhotos.size() - i5);
            ?? arrayList = new ArrayList();
            for (int i6 = r6; i6 < min; i6++) {
                int i7 = i5 + i6;
                if (i7 < selectedPhotosOrder.size()) {
                    p07 p07Var = (p07) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    moa moaVar = new moa();
                    boolean z7 = p07Var.b;
                    if (z7 || (str = p07Var.h) == null) {
                        String str2 = p07Var.I;
                        if (str2 != null) {
                            moaVar.c = str2;
                        }
                    } else {
                        moaVar.c = str;
                    }
                    moaVar.e = p07Var.c;
                    moaVar.f = p07Var.g;
                    moaVar.o = z7;
                    CharSequence charSequence = p07Var.a;
                    moaVar.d = charSequence != null ? charSequence.toString() : null;
                    moaVar.i = p07Var.n;
                    moaVar.j = p07Var.r;
                    moaVar.h = p07Var.x;
                    moaVar.k = p07Var.s;
                    moaVar.r = p07Var.L;
                    moaVar.t = noa.h(p07Var.a);
                    moaVar.u = p07Var.M;
                    arrayList.add(moaVar);
                    p07Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((moa) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = xl8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = xl8Var.f1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            noa.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, xl8Var.F1.getSendMonoForumPeerId(), xl8Var.F1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        xl8Var.F1.setFieldText("");
        xl8Var.U(j2 <= 0 ? z10 : z11);
    }

    @Override // x32
    public final boolean J0() {
        return false;
    }

    @Override // x32
    public final void s0() {
        this.a.F1.V();
    }

    @Override // x32
    public final void u(o1 o1Var) {
        v18.f(this.a.g2).d(o1Var);
    }

    @Override // x32
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        xl8 xl8Var = this.a;
        TL_stories.StoryItem storyItem = xl8Var.s1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = xl8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = xl8Var.f1;
        iu3 iu3Var = noa.M;
        new Thread(new kma(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        xl8Var.U(j2 <= 0);
    }

    @Override // x32
    public final void n0() {
    }

    @Override // x32
    public final void C0(TLRPC.User user) {
    }

    @Override // x32
    public final void w0(Object obj) {
    }
}
