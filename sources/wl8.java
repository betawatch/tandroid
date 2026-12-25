// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class wl8 implements zwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ em8 b;
    public final /* synthetic */ hm8 c;

    public /* synthetic */ wl8(em8 em8Var, hm8 hm8Var, byte b) {
        this.a = b;
        this.b = em8Var;
        this.c = hm8Var;
    }

    @Override // zwc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        hm8 hm8Var = this.c;
        em8 em8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                long currentTimeMillis = System.currentTimeMillis();
                jm8 jm8Var = em8Var.x;
                u50 u50Var = jm8Var.q2;
                mvb mvbVar = (mvb) u50Var.c;
                if (mvbVar != null) {
                    mvbVar.firstFrameRendered = false;
                    u50Var.a = false;
                    mvbVar.setOnReadyListener(new wk8(runnable, currentTimeMillis, (byte) 1));
                    ((evb) jm8Var.u1).g(false);
                    yi9 yi9Var = jm8Var.d0;
                    if (yi9Var != null) {
                        yi9Var.setAnimation(hm8Var.u);
                    }
                    if (jm8Var.v2 > 0 && l.longValue() > jm8Var.v2 - 1400) {
                        l = 0L;
                    }
                    jm8Var.I0(l.longValue(), true);
                    jm8Var.x3 = false;
                    cn.h3(runnable, 400L);
                    if (bool.booleanValue()) {
                        jm8Var.W0(false);
                        break;
                    }
                } else {
                    ((evb) jm8Var.u1).g(false);
                    jm8Var.setActive(true);
                    jm8Var.x3 = false;
                    jm8Var.M0 = new dy2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        jm8Var.W0(false);
                    }
                    cn.h3(runnable, 400L);
                    break;
                }
                break;
            default:
                Long l2 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                long currentTimeMillis2 = System.currentTimeMillis();
                jm8 jm8Var2 = em8Var.x;
                u50 u50Var2 = jm8Var2.q2;
                mvb mvbVar2 = (mvb) u50Var2.c;
                if (mvbVar2 != null) {
                    mvbVar2.firstFrameRendered = false;
                    u50Var2.a = false;
                    mvbVar2.setOnReadyListener(new wk8(runnable2, currentTimeMillis2, (byte) 2));
                    ((evb) jm8Var2.u1).g(false);
                    yi9 yi9Var2 = jm8Var2.d0;
                    if (yi9Var2 != null) {
                        yi9Var2.setAnimation(hm8Var.u);
                    }
                    if (jm8Var2.v2 > 0 && l2.longValue() > jm8Var2.v2 - 1400) {
                        l2 = 0L;
                    }
                    jm8Var2.I0(l2.longValue(), true);
                    jm8Var2.x3 = false;
                    cn.h3(runnable2, 400L);
                    if (bool2.booleanValue()) {
                        jm8Var2.W0(false);
                        break;
                    }
                } else {
                    ((evb) jm8Var2.u1).g(false);
                    jm8Var2.setActive(true);
                    jm8Var2.x3 = false;
                    jm8Var2.M0 = new dy2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        jm8Var2.W0(false);
                    }
                    cn.h3(runnable2, 400L);
                    break;
                }
                break;
        }
    }
}
