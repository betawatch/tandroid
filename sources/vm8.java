// default package

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vm8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an8 b;

    public /* synthetic */ vm8(an8 an8Var, byte b) {
        this.a = b;
        this.b = an8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        an8 an8Var = this.b;
        switch (b) {
            case 0:
                fn8 fn8Var = an8Var.x;
                mpb mpbVar = fn8Var.s1.b;
                if (mpbVar != null) {
                    mpbVar.a();
                    fn8Var.b1();
                }
                an8 an8Var2 = fn8Var.X0;
                if (an8Var2 != null) {
                    an8Var2.a();
                    break;
                }
                break;
            case 1:
                fn8 fn8Var2 = an8Var.x;
                fn8Var2.o0();
                an8 an8Var3 = fn8Var2.X0;
                if (an8Var3 != null) {
                    an8Var3.a();
                    break;
                }
                break;
            case 2:
                an8Var.x.h3.b();
                break;
            case 3:
                fn8 fn8Var3 = an8Var.x;
                q57.e0(fn8Var3.g2).S1(fn8Var3.f1);
                fn8Var3.w1.l0(fn8Var3.f1, true, false);
                an8 an8Var4 = fn8Var3.X0;
                if (an8Var4 != null) {
                    an8Var4.a();
                    break;
                }
                break;
            case 4:
                fn8 fn8Var4 = an8Var.x;
                fn8Var4.U0(fn8Var4.f1);
                an8 an8Var5 = fn8Var4.X0;
                if (an8Var5 != null) {
                    an8Var5.a();
                    break;
                }
                break;
            case 5:
                fn8 fn8Var5 = an8Var.x;
                fn8Var5.U0(fn8Var5.f1);
                an8 an8Var6 = fn8Var5.X0;
                if (an8Var6 != null) {
                    an8Var6.a();
                    break;
                }
                break;
            case 6:
                fn8 fn8Var6 = an8Var.x;
                fn8Var6.G0();
                an8 an8Var7 = fn8Var6.X0;
                if (an8Var7 != null) {
                    an8Var7.a();
                    break;
                }
                break;
            case 7:
                fn8 fn8Var7 = an8Var.x;
                an.g(fn8Var7.s1.b());
                fn8Var7.C0();
                an8 an8Var8 = fn8Var7.X0;
                if (an8Var8 != null) {
                    an8Var8.a();
                    break;
                }
                break;
            case 8:
                fn8 fn8Var8 = an8Var.x;
                fn8Var8.N0(false);
                an8 an8Var9 = fn8Var8.X0;
                if (an8Var9 != null) {
                    an8Var9.a();
                    break;
                }
                break;
            case 9:
                fn8 fn8Var9 = an8Var.x;
                en8 en8Var = fn8Var9.s1;
                en8Var.a.translated = false;
                ypb ypbVar = kq7.w1(fn8Var9.g2).S1().k;
                TL_stories.StoryItem storyItem = en8Var.a;
                ypbVar.k(storyItem.dialogId, storyItem);
                fn8Var9.Z();
                fn8Var9.W0(false);
                an8 an8Var10 = fn8Var9.X0;
                if (an8Var10 != null) {
                    an8Var10.a();
                    break;
                }
                break;
            case 10:
                fn8 fn8Var10 = an8Var.x;
                en8 en8Var2 = fn8Var10.s1;
                en8Var2.a.translated = true;
                fn8Var10.Z();
                bn8 bn8Var = fn8Var10.u1;
                if (bn8Var != null) {
                    ewb ewbVar = ((vvb) bn8Var).d;
                    ewbVar.c1 = true;
                    ewbVar.U();
                }
                ypb ypbVar2 = kq7.w1(fn8Var10.g2).S1().k;
                TL_stories.StoryItem storyItem2 = en8Var2.a;
                ypbVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                rm8 rm8Var = new rm8(an8Var, (byte) 0);
                l9e l9eVar = kq7.w1(fn8Var10.g2).o4;
                TL_stories.StoryItem storyItem3 = en8Var2.a;
                hv hvVar = new hv(rm8Var, currentTimeMillis, (byte) 25);
                HashSet hashSet = l9eVar.P;
                if (storyItem3 != null) {
                    j9e j9eVar = new j9e();
                    String D0 = a8e.D0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, D0)) {
                        hvVar.run();
                    } else if (hashSet.contains(j9eVar)) {
                        hvVar.run();
                    } else {
                        hashSet.add(j9eVar);
                        ecd ecdVar = new ecd();
                        ecdVar.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = storyItem3.caption;
                        tL_textWithEntities.entities = storyItem3.entities;
                        ecdVar.text.add(tL_textWithEntities);
                        ecdVar.to_lang = l9e.F(D0);
                        l9eVar.getConnectionsManager().sendRequest(ecdVar, new hq0((Object) l9eVar, (Object) storyItem3, (Object) D0, (Object) j9eVar, (Object) hvVar, (Object) tL_textWithEntities, (byte) 7));
                    }
                }
                fn8Var10.W0(false);
                fn8Var10.L2 = true;
                fn8Var10.o0.E(true);
                an8 an8Var11 = fn8Var10.X0;
                if (an8Var11 != null) {
                    an8Var11.a();
                    break;
                }
                break;
            case 11:
                fn8 fn8Var11 = an8Var.x;
                fn8Var11.G0();
                an8 an8Var12 = fn8Var11.X0;
                if (an8Var12 != null) {
                    an8Var12.a();
                    break;
                }
                break;
            case 12:
                fn8 fn8Var12 = an8Var.x;
                an.g(fn8Var12.s1.b());
                fn8Var12.C0();
                an8 an8Var13 = fn8Var12.X0;
                if (an8Var13 != null) {
                    an8Var13.a();
                    break;
                }
                break;
            case 13:
                fn8 fn8Var13 = an8Var.x;
                fn8Var13.N0(false);
                an8 an8Var14 = fn8Var13.X0;
                if (an8Var14 != null) {
                    an8Var14.a();
                    break;
                }
                break;
            case 14:
                ym6 ym6Var = ym6.Q;
                if (ym6Var != null) {
                    ym6Var.H();
                }
                an8 an8Var15 = an8Var.x.X0;
                if (an8Var15 != null) {
                    an8Var15.a();
                    break;
                }
                break;
            default:
                an8Var.x.i3.b();
                break;
        }
    }
}
