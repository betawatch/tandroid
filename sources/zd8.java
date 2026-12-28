// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zd8 implements p22 {
    public final /* synthetic */ bf8 a;

    public zd8(bf8 bf8Var) {
        this.a = bf8Var;
    }

    @Override // p22
    public final void B0() {
        this.a.F1.W();
    }

    @Override // p22
    public final boolean K1() {
        return false;
    }

    @Override // p22
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        j5 accountInstance;
        bf8 bf8Var = this.a;
        TL_stories.StoryItem storyItem = bf8Var.s1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = bf8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = bf8Var.f1;
        is3 is3Var = vfa.M;
        new Thread(new sda(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        bf8Var.U(j2 <= 0);
    }

    @Override // p22
    public final boolean a0() {
        return this.a.A0();
    }

    @Override // p22
    public final void k(o1 o1Var) {
        yv7.f(this.a.g2).d(o1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // p22
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        j5 accountInstance;
        boolean z5;
        String str;
        bf8 bf8Var = this.a;
        if (!bf8Var.n0.q0 || (storyItem = bf8Var.s1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || bf8Var.m2.s1.getSelectedPhotos().isEmpty())) {
            w51 w51Var = bf8Var.m2;
            if (w51Var != null) {
                w51Var.X(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            bf8Var.m2.V(true);
        }
        HashMap<Object, Object> selectedPhotos = bf8Var.m2.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = bf8Var.m2.s1.getSelectedPhotosOrder();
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
                    uu6 uu6Var = (uu6) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    ufa ufaVar = new ufa();
                    boolean z7 = uu6Var.b;
                    if (z7 || (str = uu6Var.h) == null) {
                        String str2 = uu6Var.I;
                        if (str2 != null) {
                            ufaVar.c = str2;
                        }
                    } else {
                        ufaVar.c = str;
                    }
                    ufaVar.e = uu6Var.c;
                    ufaVar.f = uu6Var.g;
                    ufaVar.o = z7;
                    CharSequence charSequence = uu6Var.a;
                    ufaVar.d = charSequence != null ? charSequence.toString() : null;
                    ufaVar.i = uu6Var.n;
                    ufaVar.j = uu6Var.r;
                    ufaVar.h = uu6Var.x;
                    ufaVar.k = uu6Var.s;
                    ufaVar.r = uu6Var.L;
                    ufaVar.t = vfa.h(uu6Var.a);
                    ufaVar.u = uu6Var.M;
                    arrayList.add(ufaVar);
                    uu6Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((ufa) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = bf8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = bf8Var.f1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            vfa.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, bf8Var.F1.getSendMonoForumPeerId(), bf8Var.F1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        bf8Var.F1.setFieldText("");
        bf8Var.U(j2 <= 0 ? z10 : z11);
    }

    @Override // p22
    public final void p0() {
    }

    @Override // p22
    public final void K0(Object obj) {
    }

    @Override // p22
    public final void W(qzc qzcVar) {
    }
}
