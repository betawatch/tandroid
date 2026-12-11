// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wc8 implements v22 {
    public final /* synthetic */ zd8 a;

    public wc8(zd8 zd8Var) {
        this.a = zd8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // v22
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        k5 accountInstance;
        boolean z5;
        String str;
        zd8 zd8Var = this.a;
        if (!zd8Var.j0.n0 || (storyItem = zd8Var.o1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || zd8Var.i2.p1.getSelectedPhotos().isEmpty())) {
            o51 o51Var = zd8Var.i2;
            if (o51Var != null) {
                o51Var.Y(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            zd8Var.i2.W(true);
        }
        HashMap<Object, Object> selectedPhotos = zd8Var.i2.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = zd8Var.i2.p1.getSelectedPhotosOrder();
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
                    vt6 vt6Var = (vt6) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    hfa hfaVar = new hfa();
                    boolean z7 = vt6Var.b;
                    if (z7 || (str = vt6Var.h) == null) {
                        String str2 = vt6Var.I;
                        if (str2 != null) {
                            hfaVar.c = str2;
                        }
                    } else {
                        hfaVar.c = str;
                    }
                    hfaVar.e = vt6Var.c;
                    hfaVar.f = vt6Var.g;
                    hfaVar.o = z7;
                    CharSequence charSequence = vt6Var.a;
                    hfaVar.d = charSequence != null ? charSequence.toString() : null;
                    hfaVar.i = vt6Var.n;
                    hfaVar.j = vt6Var.r;
                    hfaVar.h = vt6Var.x;
                    hfaVar.k = vt6Var.s;
                    hfaVar.r = vt6Var.L;
                    hfaVar.t = ifa.h(vt6Var.a);
                    hfaVar.u = vt6Var.M;
                    arrayList.add(hfaVar);
                    vt6Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((hfa) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = zd8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = zd8Var.b1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            ifa.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, zd8Var.B1.getSendMonoForumPeerId(), zd8Var.B1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        zd8Var.B1.setFieldText("");
        zd8Var.U(j2 <= 0 ? z10 : z11);
    }

    @Override // v22
    public final boolean E0() {
        return false;
    }

    @Override // v22
    public final void h0() {
        this.a.B1.V();
    }

    @Override // v22
    public final void m(p1 p1Var) {
        ru7.f(this.a.c2).d(p1Var);
    }

    @Override // v22
    public final boolean w() {
        return this.a.A0();
    }

    @Override // v22
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        zd8 zd8Var = this.a;
        TL_stories.StoryItem storyItem = zd8Var.o1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = zd8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = zd8Var.b1;
        cr3 cr3Var = ifa.J;
        new Thread(new fda(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        zd8Var.U(j2 <= 0);
    }

    @Override // v22
    public final void a0() {
    }

    @Override // v22
    public final void o0(Object obj) {
    }

    @Override // v22
    public final void z0(TLRPC.User user) {
    }
}
