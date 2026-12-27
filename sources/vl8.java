// default package

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vl8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am8 b;

    public /* synthetic */ vl8(am8 am8Var, byte b) {
        this.a = b;
        this.b = am8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        am8 am8Var = this.b;
        switch (b) {
            case 0:
                fm8 fm8Var = am8Var.x;
                mob mobVar = fm8Var.s1.b;
                if (mobVar != null) {
                    mobVar.a();
                    fm8Var.b1();
                }
                am8 am8Var2 = fm8Var.X0;
                if (am8Var2 != null) {
                    am8Var2.a();
                    break;
                }
                break;
            case 1:
                fm8 fm8Var2 = am8Var.x;
                fm8Var2.o0();
                am8 am8Var3 = fm8Var2.X0;
                if (am8Var3 != null) {
                    am8Var3.a();
                    break;
                }
                break;
            case 2:
                am8Var.x.h3.b();
                break;
            case 3:
                fm8 fm8Var3 = am8Var.x;
                c57.e0(fm8Var3.g2).S1(fm8Var3.f1);
                fm8Var3.w1.l0(fm8Var3.f1, true, false);
                am8 am8Var4 = fm8Var3.X0;
                if (am8Var4 != null) {
                    am8Var4.a();
                    break;
                }
                break;
            case 4:
                fm8 fm8Var4 = am8Var.x;
                fm8Var4.U0(fm8Var4.f1);
                am8 am8Var5 = fm8Var4.X0;
                if (am8Var5 != null) {
                    am8Var5.a();
                    break;
                }
                break;
            case 5:
                fm8 fm8Var5 = am8Var.x;
                fm8Var5.U0(fm8Var5.f1);
                am8 am8Var6 = fm8Var5.X0;
                if (am8Var6 != null) {
                    am8Var6.a();
                    break;
                }
                break;
            case 6:
                fm8 fm8Var6 = am8Var.x;
                fm8Var6.G0();
                am8 am8Var7 = fm8Var6.X0;
                if (am8Var7 != null) {
                    am8Var7.a();
                    break;
                }
                break;
            case 7:
                fm8 fm8Var7 = am8Var.x;
                an.g(fm8Var7.s1.b());
                fm8Var7.C0();
                am8 am8Var8 = fm8Var7.X0;
                if (am8Var8 != null) {
                    am8Var8.a();
                    break;
                }
                break;
            case 8:
                fm8 fm8Var8 = am8Var.x;
                fm8Var8.N0(false);
                am8 am8Var9 = fm8Var8.X0;
                if (am8Var9 != null) {
                    am8Var9.a();
                    break;
                }
                break;
            case 9:
                fm8 fm8Var9 = am8Var.x;
                em8 em8Var = fm8Var9.s1;
                em8Var.a.translated = false;
                zob zobVar = wp7.w1(fm8Var9.g2).S1().k;
                TL_stories.StoryItem storyItem = em8Var.a;
                zobVar.k(storyItem.dialogId, storyItem);
                fm8Var9.Z();
                fm8Var9.W0(false);
                am8 am8Var10 = fm8Var9.X0;
                if (am8Var10 != null) {
                    am8Var10.a();
                    break;
                }
                break;
            case 10:
                fm8 fm8Var10 = am8Var.x;
                em8 em8Var2 = fm8Var10.s1;
                em8Var2.a.translated = true;
                fm8Var10.Z();
                bm8 bm8Var = fm8Var10.u1;
                if (bm8Var != null) {
                    gvb gvbVar = ((xub) bm8Var).d;
                    gvbVar.c1 = true;
                    gvbVar.U();
                }
                zob zobVar2 = wp7.w1(fm8Var10.g2).S1().k;
                TL_stories.StoryItem storyItem2 = em8Var2.a;
                zobVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                rl8 rl8Var = new rl8(am8Var, (byte) 0);
                z7e z7eVar = wp7.w1(fm8Var10.g2).o4;
                TL_stories.StoryItem storyItem3 = em8Var2.a;
                hv hvVar = new hv(rl8Var, currentTimeMillis, (byte) 24);
                HashSet hashSet = z7eVar.P;
                if (storyItem3 != null) {
                    x7e x7eVar = new x7e();
                    String D0 = o6e.D0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, D0)) {
                        hvVar.run();
                    } else if (hashSet.contains(x7eVar)) {
                        hvVar.run();
                    } else {
                        hashSet.add(x7eVar);
                        uad uadVar = new uad();
                        uadVar.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = storyItem3.caption;
                        tL_textWithEntities.entities = storyItem3.entities;
                        uadVar.text.add(tL_textWithEntities);
                        uadVar.to_lang = z7e.F(D0);
                        z7eVar.getConnectionsManager().sendRequest(uadVar, new hq0((Object) z7eVar, (Object) storyItem3, (Object) D0, (Object) x7eVar, (Object) hvVar, (Object) tL_textWithEntities, (byte) 7));
                    }
                }
                fm8Var10.W0(false);
                fm8Var10.L2 = true;
                fm8Var10.o0.E(true);
                am8 am8Var11 = fm8Var10.X0;
                if (am8Var11 != null) {
                    am8Var11.a();
                    break;
                }
                break;
            case 11:
                fm8 fm8Var11 = am8Var.x;
                fm8Var11.G0();
                am8 am8Var12 = fm8Var11.X0;
                if (am8Var12 != null) {
                    am8Var12.a();
                    break;
                }
                break;
            case 12:
                fm8 fm8Var12 = am8Var.x;
                an.g(fm8Var12.s1.b());
                fm8Var12.C0();
                am8 am8Var13 = fm8Var12.X0;
                if (am8Var13 != null) {
                    am8Var13.a();
                    break;
                }
                break;
            case 13:
                fm8 fm8Var13 = am8Var.x;
                fm8Var13.N0(false);
                am8 am8Var14 = fm8Var13.X0;
                if (am8Var14 != null) {
                    am8Var14.a();
                    break;
                }
                break;
            case 14:
                wm6 wm6Var = wm6.Q;
                if (wm6Var != null) {
                    wm6Var.H();
                }
                am8 am8Var15 = am8Var.x.X0;
                if (am8Var15 != null) {
                    am8Var15.a();
                    break;
                }
                break;
            default:
                am8Var.x.i3.b();
                break;
        }
    }
}
