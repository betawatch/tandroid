// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Paint;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class zh8 extends ry0 {
    public static final /* synthetic */ int E1 = 0;
    public z32 A1;
    public final ArrayList B1;
    public final ArrayList C1;
    public final TLRPC.TL_userContact_old2 D1;
    public final wh8 h1;
    public final rh8 i1;
    public final LinearLayout j1;
    public final sh8 k1;
    public final View l1;
    public final View m1;
    public final TextView n1;
    public final e o1;
    public boolean p1;
    public final Paint q1;
    public int r1;
    public AnimatorSet s1;
    public AnimatorSet t1;
    public final int u1;
    public final int v1;
    public final int w1;
    public final int x1;
    public final int y1;
    public final boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zh8(e eVar, vx2 vx2Var, TLRPC.User user, Uri uri, File file, String str, String str2, String str3, final k0c k0cVar) {
        super(1, k0cVar, (Context) eVar.getParentActivity(), false);
        ArrayList g2;
        ArrayList<TLRPC.RestrictionReason> arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i;
        final int i2;
        byte b = 0;
        this.q1 = new Paint(1);
        this.B1 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        this.C1 = arrayList4;
        String str4 = str2;
        String str5 = str3;
        String m = yx2.m(0, str4, str5);
        ArrayList arrayList5 = new ArrayList();
        if (uri != null) {
            g2 = bm.g2(uri, this.a, false, arrayList5, m);
        } else if (file != null) {
            g2 = bm.g2(Uri.fromFile(file), this.a, false, arrayList5, m);
            file.delete();
            this.z1 = true;
        } else {
            if (str != null) {
                am amVar = new am();
                amVar.c = 0;
                String concat = "TEL;MOBILE:+".concat(str);
                amVar.b = concat;
                amVar.a.add(concat);
                arrayList4.add(amVar);
                this.z1 = true;
            } else {
                String str6 = vx2Var.b;
                if (str6 != null) {
                    g2 = bm.g2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str6), this.a, true, arrayList5, m);
                } else {
                    am amVar2 = new am();
                    amVar2.c = 0;
                    String str7 = "TEL;MOBILE:+" + vx2Var.m.phone;
                    amVar2.b = str7;
                    amVar2.a.add(str7);
                    arrayList4.add(amVar2);
                }
            }
            g2 = null;
        }
        TLRPC.User user2 = (user != null || vx2Var == null) ? user : vx2Var.m;
        if (g2 != null) {
            for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                am amVar3 = (am) arrayList5.get(i3);
                if (amVar3.c == 0) {
                    int i4 = 0;
                    while (true) {
                        int size = this.C1.size();
                        ArrayList arrayList6 = this.C1;
                        if (i4 >= size) {
                            arrayList6.add(amVar3);
                            break;
                        } else {
                            if (((am) arrayList6.get(i4)).c(false).equals(amVar3.c(false))) {
                                amVar3.d = false;
                                break;
                            }
                            i4++;
                        }
                    }
                } else {
                    this.B1.add(amVar3);
                }
            }
            if (!g2.isEmpty()) {
                TLRPC.User user3 = (TLRPC.User) g2.get(0);
                arrayList = user3.restriction_reason;
                if (TextUtils.isEmpty(str4)) {
                    String str8 = user3.first_name;
                    str5 = user3.last_name;
                    str4 = str8;
                }
                TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
                this.D1 = tL_userContact_old2;
                if (user2 == null) {
                    tL_userContact_old2.id = user2.id;
                    tL_userContact_old2.access_hash = user2.access_hash;
                    tL_userContact_old2.photo = user2.photo;
                    tL_userContact_old2.status = user2.status;
                    tL_userContact_old2.first_name = user2.first_name;
                    tL_userContact_old2.last_name = user2.last_name;
                    tL_userContact_old2.phone = user2.phone;
                    if (arrayList != null) {
                        tL_userContact_old2.restriction_reason = arrayList;
                    }
                } else {
                    tL_userContact_old2.first_name = str4;
                    tL_userContact_old2.last_name = str5;
                }
                this.o1 = eVar;
                final Activity parentActivity = eVar.getParentActivity();
                arrayList2 = this.B1;
                this.u1 = 1;
                arrayList3 = this.C1;
                if (arrayList3.size() <= 1 || !arrayList2.isEmpty()) {
                    if (arrayList3.isEmpty()) {
                        int i5 = this.u1;
                        this.v1 = i5;
                        int size2 = arrayList3.size() + i5;
                        this.u1 = size2;
                        this.w1 = size2;
                    } else {
                        this.v1 = -1;
                        this.w1 = -1;
                    }
                    if (arrayList2.isEmpty()) {
                        int i6 = this.u1;
                        this.x1 = i6;
                        int size3 = arrayList2.size() + i6;
                        this.u1 = size3;
                        this.y1 = size3;
                    } else {
                        this.x1 = -1;
                        this.y1 = -1;
                    }
                } else {
                    this.v1 = -1;
                    this.w1 = -1;
                    this.x1 = -1;
                    this.y1 = -1;
                }
                qh8 qh8Var = new qh8(this, parentActivity, parentActivity);
                qh8Var.setWillNotDraw(false);
                this.b = qh8Var;
                this.t0 = false;
                this.u0 = false;
                this.h1 = new wh8(this, b);
                rh8 rh8Var = new rh8(this, parentActivity);
                this.i1 = rh8Var;
                rh8Var.setClipToPadding(false);
                rh8Var.setVerticalScrollBarEnabled(false);
                qh8Var.addView(rh8Var, n6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
                LinearLayout linearLayout = new LinearLayout(parentActivity);
                this.j1 = linearLayout;
                linearLayout.setOrientation(1);
                rh8Var.addView(linearLayout, n6f.x(-1, -1, 51));
                rh8Var.setOnScrollChangeListener(new oh8(this));
                i = this.u1;
                for (i2 = 0; i2 < i; i2++) {
                    ViewGroup l0 = this.h1.l0(parentActivity, i2);
                    this.j1.addView(l0, n6f.o(-1, -2));
                    if ((i2 >= this.v1 && i2 < this.w1) || (i2 >= this.x1 && i2 < this.y1)) {
                        l0.setBackgroundDrawable(p0c.L0(false));
                        l0.setOnClickListener(new ue((Object) this, i2, (Object) l0, (byte) 12));
                        l0.setOnLongClickListener(new View.OnLongClickListener() { // from class: ph8
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view) {
                                am amVar4;
                                zh8 zh8Var = zh8.this;
                                int i7 = i2;
                                k0c k0cVar2 = k0cVar;
                                Activity activity = parentActivity;
                                int i8 = zh8Var.v1;
                                if (i7 < i8 || i7 >= zh8Var.w1) {
                                    int i9 = zh8Var.x1;
                                    amVar4 = (i7 < i9 || i7 >= zh8Var.y1) ? null : (am) zh8Var.B1.get(i7 - i9);
                                } else {
                                    amVar4 = (am) zh8Var.C1.get(i7 - i8);
                                }
                                if (amVar4 == null) {
                                    return false;
                                }
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", amVar4.c(false)));
                                if (j41.a(zh8Var.o1)) {
                                    if (amVar4.c == 3) {
                                        new j41((FrameLayout) zh8Var.b, k0cVar2).k(false).j();
                                        return true;
                                    }
                                    t31 t31Var = new t31(activity, k0cVar2);
                                    int i10 = amVar4.c;
                                    ud6 ud6Var = t31Var.b;
                                    if (i10 == 0) {
                                        ud6Var.setText(wi6.M0(2131746888, null));
                                        t31Var.a.setImageResource(R.drawable.msg_calls);
                                    } else if (i10 == 1) {
                                        ud6Var.setText(wi6.M0(2131751159, null));
                                        t31Var.a.setImageResource(R.drawable.msg_mention);
                                    } else {
                                        ud6Var.setText(wi6.M0(2131743671, null));
                                        t31Var.a.setImageResource(R.drawable.msg_info);
                                    }
                                    if (bm.G3()) {
                                        b41.f((FrameLayout) zh8Var.b, t31Var, 1500).j();
                                    }
                                }
                                return true;
                            }
                        });
                    }
                }
                sh8 sh8Var = new sh8(this, parentActivity);
                this.k1 = sh8Var;
                r1c.h(p0c.b5, k0cVar, sh8Var);
                sh8Var.setBackButtonImage(R.drawable.ic_ab_back);
                int i7 = p0c.d5;
                r1c.l(sh8Var, 1, i7, k0cVar);
                r1c.l(sh8Var, 3, p0c.C5, k0cVar);
                r1c.l(sh8Var, 5, i7, k0cVar);
                sh8Var.setOccupyStatusBar(false);
                sh8Var.setAlpha(0.0f);
                if (this.z1) {
                    sh8Var.setTitle(wi6.M0(2131745044, null));
                } else {
                    sh8Var.setTitle(wi6.M0(2131754442, null));
                }
                this.b.addView(sh8Var, n6f.c(-2.0f, -1));
                sh8Var.setActionBarMenuOnItemClick(new th8(this));
                View view = new View(parentActivity);
                this.l1 = view;
                view.setAlpha(0.0f);
                int i8 = p0c.P5;
                r1c.h(i8, k0cVar, view);
                this.b.addView(view, n6f.c(1.0f, -1));
                View view2 = new View(parentActivity);
                this.m1 = view2;
                r1c.h(i8, k0cVar, view2);
                view2.setAlpha(0.0f);
                this.b.addView(view2, n6f.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
                TextView textView = new TextView(parentActivity);
                this.n1 = textView;
                textView.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                textView.setGravity(17);
                textView.setTextColor(p0c.u0(p0c.Bi, this.H0));
                textView.setTextSize(1, 14.0f);
                if (this.z1) {
                    textView.setText(wi6.M0(2131745044, null));
                } else {
                    textView.setText(wi6.M0(2131754442, null));
                }
                textView.setTypeface(bm.o());
                int M = bm.M(8.0f);
                int i9 = p0c.xi;
                int u0 = p0c.u0(i9, this.H0);
                int i10 = p0c.zi;
                int u02 = p0c.u0(i10, this.H0);
                tx9 h0 = p0c.h0(M, M, M, M, u0, u02, u02);
                n1c M2 = r1c.M(i9);
                n1c M3 = r1c.M(i10);
                textView.setBackground(h0);
                r1c.j(textView, h0, M2, M3, k0cVar);
                qh8Var.addView(textView, n6f.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
                textView.setOnClickListener(new sy5(this, k0cVar, (byte) 23));
            }
        }
        arrayList = null;
        TLRPC.TL_userContact_old2 tL_userContact_old22 = new TLRPC.TL_userContact_old2();
        this.D1 = tL_userContact_old22;
        if (user2 == null) {
        }
        this.o1 = eVar;
        final Activity parentActivity2 = eVar.getParentActivity();
        arrayList2 = this.B1;
        this.u1 = 1;
        arrayList3 = this.C1;
        if (arrayList3.size() <= 1) {
        }
        if (arrayList3.isEmpty()) {
        }
        if (arrayList2.isEmpty()) {
        }
        qh8 qh8Var2 = new qh8(this, parentActivity2, parentActivity2);
        qh8Var2.setWillNotDraw(false);
        this.b = qh8Var2;
        this.t0 = false;
        this.u0 = false;
        this.h1 = new wh8(this, b);
        rh8 rh8Var2 = new rh8(this, parentActivity2);
        this.i1 = rh8Var2;
        rh8Var2.setClipToPadding(false);
        rh8Var2.setVerticalScrollBarEnabled(false);
        qh8Var2.addView(rh8Var2, n6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
        LinearLayout linearLayout2 = new LinearLayout(parentActivity2);
        this.j1 = linearLayout2;
        linearLayout2.setOrientation(1);
        rh8Var2.addView(linearLayout2, n6f.x(-1, -1, 51));
        rh8Var2.setOnScrollChangeListener(new oh8(this));
        i = this.u1;
        while (i2 < i) {
        }
        sh8 sh8Var2 = new sh8(this, parentActivity2);
        this.k1 = sh8Var2;
        r1c.h(p0c.b5, k0cVar, sh8Var2);
        sh8Var2.setBackButtonImage(R.drawable.ic_ab_back);
        int i72 = p0c.d5;
        r1c.l(sh8Var2, 1, i72, k0cVar);
        r1c.l(sh8Var2, 3, p0c.C5, k0cVar);
        r1c.l(sh8Var2, 5, i72, k0cVar);
        sh8Var2.setOccupyStatusBar(false);
        sh8Var2.setAlpha(0.0f);
        if (this.z1) {
        }
        this.b.addView(sh8Var2, n6f.c(-2.0f, -1));
        sh8Var2.setActionBarMenuOnItemClick(new th8(this));
        View view3 = new View(parentActivity2);
        this.l1 = view3;
        view3.setAlpha(0.0f);
        int i82 = p0c.P5;
        r1c.h(i82, k0cVar, view3);
        this.b.addView(view3, n6f.c(1.0f, -1));
        View view22 = new View(parentActivity2);
        this.m1 = view22;
        r1c.h(i82, k0cVar, view22);
        view22.setAlpha(0.0f);
        this.b.addView(view22, n6f.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        TextView textView2 = new TextView(parentActivity2);
        this.n1 = textView2;
        textView2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(p0c.u0(p0c.Bi, this.H0));
        textView2.setTextSize(1, 14.0f);
        if (this.z1) {
        }
        textView2.setTypeface(bm.o());
        int M4 = bm.M(8.0f);
        int i92 = p0c.xi;
        int u03 = p0c.u0(i92, this.H0);
        int i102 = p0c.zi;
        int u022 = p0c.u0(i102, this.H0);
        tx9 h02 = p0c.h0(M4, M4, M4, M4, u03, u022, u022);
        n1c M22 = r1c.M(i92);
        n1c M32 = r1c.M(i102);
        textView2.setBackground(h02);
        r1c.j(textView2, h02, M22, M32, k0cVar);
        qh8Var2.addView(textView2, n6f.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
        textView2.setOnClickListener(new sy5(this, k0cVar, (byte) 23));
    }

    @Override // ry0
    public final boolean A() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0(boolean z) {
        Integer num;
        AnimatorSet animatorSet;
        Integer num2 = 1;
        rh8 rh8Var = this.i1;
        View childAt = rh8Var.getChildAt(0);
        int top = childAt.getTop() - rh8Var.getScrollY();
        if (top < 0) {
            top = 0;
        }
        boolean z2 = top <= 0;
        sh8 sh8Var = this.k1;
        Object tag = sh8Var.getTag();
        if (z2) {
            if (tag == null) {
                num = num2;
                sh8Var.setTag(num);
                animatorSet = this.s1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.s1 = null;
                }
                View view = this.l1;
                if (z) {
                    sh8Var.setAlpha(z2 ? 1.0f : 0.0f);
                    view.setAlpha(z2 ? 1.0f : 0.0f);
                } else {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.s1 = animatorSet2;
                    animatorSet2.setDuration(180L);
                    AnimatorSet animatorSet3 = this.s1;
                    Property property = View.ALPHA;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(sh8Var, (Property<sh8, Float>) property, z2 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z2 ? 1.0f : 0.0f));
                    this.s1.addListener(new vh8(this, (byte) 0));
                    this.s1.start();
                }
            }
        } else if (tag != null) {
            num = null;
            sh8Var.setTag(num);
            animatorSet = this.s1;
            if (animatorSet != null) {
            }
            View view2 = this.l1;
            if (z) {
            }
        }
        if (this.r1 != top) {
            this.r1 = top;
            this.b.invalidate();
        }
        childAt.getBottom();
        rh8Var.getMeasuredHeight();
        boolean z3 = childAt.getBottom() - rh8Var.getScrollY() > rh8Var.getMeasuredHeight();
        View view3 = this.m1;
        if (z3) {
            if (view3.getTag() != null) {
                return;
            }
        } else if (view3.getTag() == null) {
            return;
        } else {
            num2 = null;
        }
        view3.setTag(num2);
        AnimatorSet animatorSet4 = this.t1;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
            this.t1 = null;
        }
        if (!z) {
            view3.setAlpha(z3 ? 1.0f : 0.0f);
            return;
        }
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.t1 = animatorSet5;
        animatorSet5.setDuration(180L);
        this.t1.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) View.ALPHA, z3 ? 1.0f : 0.0f));
        this.t1.addListener(new vh8(this, (byte) 1));
        this.t1.start();
    }

    @Override // ry0
    public final void l0() {
        super.l0();
        try {
            z0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // ry0, android.app.Dialog
    public final void onStart() {
        super.onStart();
        b41.a((FrameLayout) this.b, new a00((byte) 10));
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        b41.h((FrameLayout) this.b);
    }

    public final void z0() {
        TextView textView = this.n1;
        if (textView != null) {
            int u0 = p0c.u0(p0c.Bi, this.H0);
            if (!textView.isEnabled()) {
                u0 &= ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (textView.getCurrentTextColor() != u0) {
                textView.setTextColor(u0);
            }
        }
    }
}
