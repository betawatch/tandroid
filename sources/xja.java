// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xja extends mq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ xja(ViewGroup viewGroup, Object obj, byte b) {
        this.c = b;
        this.e = viewGroup;
        this.d = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0058, code lost:
    
        if (r4.d(r9) == 2) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0073, code lost:
    
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        if (r4.getAdapter().d(r9) != 2) goto L33;
     */
    @Override // mq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        ViewGroup viewGroup = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                vja vjaVar = (vja) obj;
                int i4 = vjaVar.s.J;
                vb9 adapter = vjaVar.h.getAdapter();
                tla tlaVar = (tla) viewGroup;
                pla plaVar = tlaVar.n;
                rka rkaVar = tlaVar.H;
                if (adapter != plaVar) {
                    int D1 = tlaVar.D1(vjaVar.h.getAdapter());
                    yja yjaVar = vjaVar.h;
                    if (D1 != -1) {
                        break;
                    } else if (yjaVar.getAdapter() != rkaVar) {
                        i4 = vjaVar.s.J;
                    } else if (vjaVar.h.getAdapter() == rkaVar && tlaVar.i1[5].a.isEmpty()) {
                        i4 = vjaVar.s.J;
                    } else {
                        wja wjaVar = vjaVar.s;
                        wjaVar.z1();
                        i4 = wjaVar.R.get(i);
                    }
                    return Math.min(i4, vjaVar.s.J);
                }
                break;
                break;
            case 1:
                ngf ngfVar = (ngf) obj;
                kgf kgfVar = ((pgf) viewGroup).j3;
                if (kgfVar == null) {
                    return ngfVar.J;
                }
                aff G = kgfVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? ngfVar.J : i2;
            default:
                ngf ngfVar2 = (ngf) obj;
                kgf kgfVar2 = ((pgf) viewGroup).j3;
                if (kgfVar2 == null) {
                    return ngfVar2.J;
                }
                aff G2 = kgfVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? ngfVar2.J : i3;
        }
    }
}
