// default package

import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class za6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb6 b;

    public /* synthetic */ za6(wb6 wb6Var, byte b) {
        this.a = b;
        this.b = wb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        wb6 wb6Var = this.b;
        switch (b) {
            case 0:
                m6c m6cVar = wb6Var.E0;
                if (m6cVar != null) {
                    wb6Var.E0 = null;
                    wb6Var.removeView(m6cVar);
                    break;
                }
                break;
            case 1:
                if (wb6Var.i0 != null) {
                    wb6Var.k0.postRunnable(new za6(wb6Var, b2), 200L);
                    break;
                }
                break;
            case 2:
                ad8 ad8Var = wb6Var.P0;
                if (ad8Var != null) {
                    ad8Var.invalidate();
                    break;
                }
                break;
            case 3:
                ad8 ad8Var2 = wb6Var.P0;
                if (ad8Var2 != null) {
                    ad8Var2.invalidate();
                    break;
                }
                break;
            case 4:
                wb6Var.f0();
                break;
            default:
                boolean z = vm8.e(wb6Var.u1).k;
                int i = 0;
                while (true) {
                    List list = s31.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        s31 s31Var = (s31) list.get(i);
                        int l = z ? s31Var.l() : s31Var.d();
                        String m = s31Var.m();
                        tf5 tf5Var = new tf5(wb6Var, s31Var, l, (byte) 4);
                        ub6 ub6Var = new ub6(wb6Var, wb6Var.getContext());
                        ub6Var.setIcon(l);
                        ub6Var.setText(m);
                        ub6Var.setSelected(false);
                        ub6Var.setOnClickListener(new w75(tf5Var, (byte) 21));
                        ub6Var.setOnLongClickListener(new av(wb6Var, (byte) 6));
                        wb6Var.x1.a(ub6Var, eff.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
