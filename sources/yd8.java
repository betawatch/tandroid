// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yd8 implements v22 {
    public final /* synthetic */ bf8 a;

    public yd8(bf8 bf8Var) {
        this.a = bf8Var;
    }

    @Override // v22
    public final void A(p1 p1Var) {
        ov7.f(this.a.d2).d(p1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        k5 accountInstance;
        boolean z5;
        String str;
        bf8 bf8Var = this.a;
        if (!bf8Var.k0.n0 || (storyItem = bf8Var.p1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || bf8Var.j2.p1.getSelectedPhotos().isEmpty())) {
            o51 o51Var = bf8Var.j2;
            if (o51Var != null) {
                o51Var.Y(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            bf8Var.j2.W(true);
        }
        HashMap<Object, Object> selectedPhotos = bf8Var.j2.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = bf8Var.j2.p1.getSelectedPhotosOrder();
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
                    qu6 qu6Var = (qu6) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    mga mgaVar = new mga();
                    boolean z7 = qu6Var.b;
                    if (z7 || (str = qu6Var.h) == null) {
                        String str2 = qu6Var.I;
                        if (str2 != null) {
                            mgaVar.c = str2;
                        }
                    } else {
                        mgaVar.c = str;
                    }
                    mgaVar.e = qu6Var.c;
                    mgaVar.f = qu6Var.g;
                    mgaVar.o = z7;
                    CharSequence charSequence = qu6Var.a;
                    mgaVar.d = charSequence != null ? charSequence.toString() : null;
                    mgaVar.i = qu6Var.n;
                    mgaVar.j = qu6Var.r;
                    mgaVar.h = qu6Var.x;
                    mgaVar.k = qu6Var.s;
                    mgaVar.r = qu6Var.L;
                    mgaVar.t = nga.h(qu6Var.a);
                    mgaVar.u = qu6Var.M;
                    arrayList.add(mgaVar);
                    qu6Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((mga) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = bf8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = bf8Var.c1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            nga.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, bf8Var.C1.getSendMonoForumPeerId(), bf8Var.C1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        bf8Var.C1.setFieldText("");
        bf8Var.U(j2 <= 0 ? z10 : z11);
    }

    @Override // v22
    public final void M0() {
        this.a.C1.V();
    }

    @Override // v22
    public final boolean U1() {
        return false;
    }

    @Override // v22
    public final boolean V() {
        return this.a.A0();
    }

    @Override // v22
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        bf8 bf8Var = this.a;
        TL_stories.StoryItem storyItem = bf8Var.p1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = bf8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = bf8Var.c1;
        qr3 qr3Var = nga.J;
        new Thread(new jea(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        bf8Var.U(j2 <= 0);
    }

    @Override // v22
    public final void B0() {
    }

    @Override // v22
    public final void T0(Object obj) {
    }

    @Override // v22
    public final void i1(TLRPC.User user) {
    }
}
