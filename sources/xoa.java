// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class xoa extends o8 {
    public ArrayList A;
    public boolean B;
    public uoa C;
    public gka D;
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public roa p;
    public TextView q;
    public boolean r;
    public TLRPC.Peer s;
    public TLRPC.TL_channels_sendAsPeers t;
    public la6 u;
    public View v;
    public bn9 w;
    public ug6 x;
    public Boolean y;
    public boolean z;

    @Override // o8, android.widget.PopupWindow
    public void dismiss() {
        if (this.B) {
            return;
        }
        uoa uoaVar = this.C;
        if (uoaVar != null && uoaVar.getAlpha() == 1.0f) {
            this.C.animate().alpha(0.0f).setDuration(150L).setListener(new sf8((Object) this, this.C.getContext().getSystemService("window"), (byte) 18));
        }
        this.B = true;
        d(true);
    }

    public final void k(List list, Context context, zw1 zw1Var, df dfVar, View view, int i) {
        TLRPC.User X1;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (this.z) {
            return;
        }
        if (tL_sendAsPeer.premium_required && !ztc.h(ztc.w0).p()) {
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (this.C == null) {
                this.C = new uoa(this, context);
            }
            gka gkaVar = this.D;
            if (gkaVar != null) {
                cm.r(gkaVar);
            }
            if (this.C.getParent() == null) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.format = -3;
                layoutParams.type = 99;
                layoutParams.flags |= TLObject.FLAG_31;
                if (Build.VERSION.SDK_INT >= 28) {
                    layoutParams.layoutInDisplayCutoutMode = 1;
                }
                cm.v3(windowManager, this.C, layoutParams);
                windowManager.addView(this.C, layoutParams);
            }
            if (zw1Var != null) {
                uoa uoaVar = this.C;
                xw1 xw1Var = zw1Var.Ka;
                gka gkaVar2 = new gka((Object) this, (Object) zw1Var, (byte) 5);
                dja djaVar = new dja(context, xw1Var);
                Drawable drawable = context.getDrawable(R.drawable.msg_premium_prolfilestar);
                xf0 xf0Var = djaVar.a;
                xf0Var.setImageDrawable(drawable);
                int themedColor = djaVar.getThemedColor(j6c.qj);
                djaVar.c = themedColor;
                xf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                djaVar.b.setText(cm.V2(on6.M0(2131745253, null)));
                u41 u41Var = new u41(xw1Var, context, true);
                u41Var.e(on6.M0(2131745252, null));
                u41Var.b = gkaVar2;
                djaVar.setButton(u41Var);
                w41 f = w41.f(uoaVar, djaVar, 1500);
                f.e.addCallback(new voa(this, f));
                f.j();
            }
            gka gkaVar3 = new gka((Object) this, (Object) windowManager, (byte) 6);
            this.D = gkaVar3;
            cm.g3(gkaVar3, 2500L);
            return;
        }
        this.z = true;
        bn9 bn9Var = this.w;
        woa woaVar = (woa) view;
        TLRPC.Peer peer = tL_sendAsPeer.peer;
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) dfVar.b;
        TLRPC.ChatFull chatFull = (TLRPC.ChatFull) dfVar.c;
        ep7 ep7Var = (ep7) dfVar.d;
        float f2 = ChatActivityEnterView.j9;
        if (chatActivityEnterView.u0 == null) {
            return;
        }
        if (chatFull != null) {
            chatFull.default_send_as = peer;
        }
        chatActivityEnterView.I2(true);
        c12 c12Var = chatActivityEnterView.R3;
        if (c12Var == null || !c12Var.z0(gl3.n(peer))) {
            long j = chatActivityEnterView.I3;
            long n = gl3.n(peer);
            TLRPC.ChatFull N0 = ep7Var.N0(-j);
            if (N0 != null) {
                N0.default_send_as = ep7Var.y1(n);
                ep7Var.getMessagesStorage().S1(N0, false);
                ep7Var.getNotificationCenter().k(v18.F, Long.valueOf(j), N0.default_send_as);
            }
            TLRPC.TL_messages_saveDefaultSendAs tL_messages_saveDefaultSendAs = new TLRPC.TL_messages_saveDefaultSendAs();
            tL_messages_saveDefaultSendAs.peer = ep7Var.j1(j);
            tL_messages_saveDefaultSendAs.send_as = ep7Var.j1(n);
            ep7Var.getConnectionsManager().sendRequest(tL_messages_saveDefaultSendAs, new mj7(ep7Var, j, (byte) 16), 64);
        }
        int[] iArr = new int[2];
        k3b k3bVar = woaVar.a;
        boolean isSelected = k3bVar.isSelected();
        k3bVar.getLocationInWindow(iArr);
        k3bVar.a(true, true);
        k3b k3bVar2 = new k3b(chatActivityEnterView.getContext());
        long j2 = peer.channel_id;
        if (j2 != 0) {
            TLRPC.Chat M0 = ep7Var.M0(Long.valueOf(j2));
            if (M0 != null) {
                k3bVar2.setAvatar(M0);
            }
        } else {
            long j3 = peer.user_id;
            if (j3 != 0 && (X1 = ep7Var.X1(Long.valueOf(j3))) != null) {
                k3bVar2.setAvatar(X1);
            }
        }
        for (int i2 = 0; i2 < bn9Var.getChildCount(); i2++) {
            View childAt = bn9Var.getChildAt(i2);
            if ((childAt instanceof woa) && childAt != woaVar) {
                ((woa) childAt).a.a(false, true);
            }
        }
        cm.g3(new eq1((Object) chatActivityEnterView, (Object) k3bVar2, (Object) iArr, (Object) woaVar, (byte) 3), isSelected ? 0L : 200L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(j7b... j7bVarArr) {
        roa roaVar = this.p;
        la6 la6Var = this.u;
        ArrayList arrayList = this.A;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        Object[] objArr = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((j7b) obj).d();
        }
        arrayList.clear();
        la6Var.setPivotX(cm.M(8.0f));
        la6Var.setPivotY(la6Var.getMeasuredHeight() - cm.M(8.0f));
        roaVar.setPivotX(0.0f);
        roaVar.setPivotY(0.0f);
        la6Var.setScaleX(1.0f);
        la6Var.setScaleY(1.0f);
        roaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        j7b j7bVar = new j7b(la6Var, j7b.q);
        j7bVar.m = fr1.k(0.25f, 750.0f, 1.0f);
        final Object[] objArr2 = objArr == true ? 1 : 0;
        j7bVar.b(new ey3(this) { // from class: ooa
            public final /* synthetic */ xoa b;

            {
                this.b = this;
            }

            @Override // ey3
            public final void a(j7b j7bVar2, float f, float f2) {
                byte b = objArr2;
                xoa xoaVar = this.b;
                switch (b) {
                    case 0:
                        xoaVar.p.setScaleX(1.0f / f);
                        break;
                    default:
                        xoaVar.p.setScaleY(1.0f / f);
                        break;
                }
            }
        });
        j7b j7bVar2 = new j7b(la6Var, j7b.r);
        j7bVar2.m = fr1.k(0.25f, 750.0f, 1.0f);
        final char c = 1 == true ? 1 : 0;
        j7bVar2.b(new ey3(this) { // from class: ooa
            public final /* synthetic */ xoa b;

            {
                this.b = this;
            }

            @Override // ey3
            public final void a(j7b j7bVar22, float f, float f2) {
                byte b = c;
                xoa xoaVar = this.b;
                switch (b) {
                    case 0:
                        xoaVar.p.setScaleX(1.0f / f);
                        break;
                    default:
                        xoaVar.p.setScaleY(1.0f / f);
                        break;
                }
            }
        });
        cy3 cy3Var = j7b.v;
        j7b j7bVar3 = new j7b(la6Var, cy3Var);
        j7bVar3.m = fr1.k(0.0f, 750.0f, 1.0f);
        j7b j7bVar4 = new j7b(roaVar, cy3Var);
        j7bVar4.m = fr1.k(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(j7bVar, j7bVar2, j7bVar3, j7bVar4));
        for (j7b j7bVar5 : j7bVarArr) {
            if (j7bVar5 != null) {
                arrayList3.add(j7bVar5);
            }
        }
        this.r = j7bVarArr.length > 0;
        ((j7b) arrayList3.get(0)).a(new ey0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            j7b j7bVar6 = (j7b) obj2;
            arrayList.add(j7bVar6);
            j7bVar6.a(new y31(this, j7bVar6, (byte) 5));
            j7bVar6.h();
        }
    }

    @Override // o8, android.widget.PopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.F = i2;
        this.G = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}
