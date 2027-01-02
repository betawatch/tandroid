// default package

import java.util.Collections;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ yh3(dk3 dk3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = dk3Var;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        jlb jlbVar;
        byte b = this.a;
        boolean z = this.d;
        long j = this.c;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                dk3 dk3Var2 = this.b;
                o3b S1 = dk3Var2.getMessagesController().S1();
                long j2 = this.c;
                boolean z2 = this.d;
                S1.l0(j2, z2, false);
                xy6 xy6Var = new xy6((byte) 10, false);
                xy6Var.b = new yh3(dk3Var2, j2, z2, (byte) 1);
                xy6Var.c = new yh3(dk3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    w8d b2 = dk3Var2.getMessagesController().b2(Long.valueOf(j2));
                    str = wu2.m(15, b2.first_name, null);
                    jlbVar = b2;
                } else {
                    jlb O0 = dk3Var2.getMessagesController().O0(Long.valueOf(-j2));
                    str = O0.title;
                    jlbVar = O0;
                }
                dk3Var2.W = d41.Y().V(Collections.singletonList(jlbVar), dk3Var2.N3() ? pm.X2(md6.a0("StoriesMovedToDialogs", null, 2131744141, str)) : pm.X2(md6.a0("StoriesMovedToContacts", null, 2131744142, wu2.m(15, str, null))), null, xy6Var).j();
                break;
            case 1:
                dk3Var.getMessagesController().S1().l0(j, !z, false);
                break;
            default:
                dk3Var.getMessagesController().S1().l0(j, z, true);
                break;
        }
    }
}
