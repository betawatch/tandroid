// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wh8 extends e implements kv7 {
    public int E;
    public final boolean F;
    public boolean G;
    public String H;
    public int I;
    public boolean J;
    public final gu6 K;
    public ag9 L;
    public t82 M;
    public sh8 N;
    public tcb O;
    public do2 P;
    public t7 Q;
    public c8 R;
    public int S;
    public boolean T;
    public final byte U;
    public final gw1 V;
    public fh9 W;
    public byte X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public FrameLayout a0;
    public final HashMap b;
    public q86 b0;
    public final ArrayList c;
    public wb c0;
    public Editable d;
    public View d0;
    public boolean e;
    public jx3 e0;
    public final ArrayList f;
    public ImageView f0;
    public rh8 g0;
    public final HashMap h;
    public byte h0;
    public final TextPaint i0;
    public final RectF j0;
    public final Paint k0;
    public AnimatorSet l0;
    public boolean m0;
    public final ArrayList n;
    public o8 n0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout o0;
    public c8[] p0;
    public String q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public final boolean s0;
    public uh8 t0;
    public vh8 u0;
    public final int v0;
    public String w;
    public final int w0;
    public String x;
    public final int x0;
    public int y;
    public final qh8 y0;

    /* JADX WARN: Multi-variable type inference failed */
    public wh8(int i, gu6 gu6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, gw1 gw1Var, boolean z2) {
        super(null);
        this.f = new ArrayList();
        this.h = new HashMap();
        this.n = new ArrayList();
        this.s = true;
        this.J = true;
        this.S = 100;
        this.h0 = (byte) 3;
        this.i0 = new TextPaint(1);
        this.j0 = new RectF();
        this.k0 = new Paint(1);
        this.r0 = true;
        this.y0 = new qh8(this);
        this.K = gu6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.U = i2;
        this.V = gw1Var;
        this.F = z;
        this.s0 = z2;
        if (gu6Var == null) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("web_recent_search", 0);
            int i3 = sharedPreferences.getInt("count", 0);
            for (int i4 = 0; i4 < i3; i4++) {
                String string = sharedPreferences.getString("recent" + i4, null);
                if (string == null) {
                    break;
                }
                this.n.add(string);
            }
        }
        if (z2) {
            this.v0 = vxb.dh;
            this.w0 = vxb.Qg;
            this.x0 = vxb.Rg;
        } else {
            this.v0 = vxb.b5;
            this.w0 = vxb.d5;
            this.x0 = vxb.C5;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.X9));
    }

    public final int c0(int i, Object obj) {
        boolean z = obj instanceof qu6;
        Object valueOf = z ? Integer.valueOf(((qu6) obj).C) : obj instanceof uu6 ? ((uu6) obj).B : null;
        if (valueOf == null) {
            return -1;
        }
        HashMap hashMap = this.b;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = this.c;
        if (!containsKey) {
            hashMap.put(valueOf, obj);
            arrayList.add(valueOf);
            return -1;
        }
        hashMap.remove(valueOf);
        int indexOf = arrayList.indexOf(valueOf);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        if (this.e) {
            n0();
        }
        if (i >= 0) {
            if (z) {
                ((qu6) obj).e();
            } else if (obj instanceof uu6) {
                ((uu6) obj).e();
            }
            this.y0.X(i);
        }
        return indexOf;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.Z = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.v0;
        xyb.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.w0;
        xyb.l(aVar2, 5, i2, null);
        xyb.l(this.actionBar, 1, i2, null);
        byte b = 3;
        xyb.l(this.actionBar, 3, this.x0, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        gu6 gu6Var = this.K;
        if (gu6Var != null) {
            this.actionBar.setTitle(gu6Var.c);
        } else if (!z) {
            this.actionBar.setTitle(fi6.M0(2131745401, null));
        } else if (z) {
            this.actionBar.setTitle(fi6.M0(2131745404, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new ly5(this, (byte) 20));
        if (this.m0) {
            t7 a = this.actionBar.x().a(0, R.drawable.ic_ab_other);
            a.setSubMenuDelegate(new vl4((Object) this, (byte) 25));
            this.R = a.e(1, R.drawable.msg_list, fi6.M0(2131744979, null));
            a.e(2, R.drawable.msg_openin, fi6.M0(2131747438, null));
        }
        if (gu6Var == null) {
            t7 a2 = this.actionBar.x().a(0, R.drawable.outline_header_search);
            a2.N();
            a2.I = new ln0(this);
            this.Q = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            xyb.X(searchField, i2, null);
            xyb.v(searchField, i2, null);
            xyb.D(searchField, vxb.Ge, null);
            if (!z) {
                this.Q.setSearchFieldHint(fi6.M0(2131745401, null));
            } else if (z) {
                this.Q.setSearchFieldHint(fi6.M0(2131745404, null));
            }
        }
        rh8 rh8Var = new rh8(this, context);
        this.g0 = rh8Var;
        xyb.h(i, null, rh8Var);
        this.fragmentView = this.g0;
        ag9 ag9Var = new ag9(context, null);
        this.L = ag9Var;
        ag9Var.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(50.0f));
        this.L.setClipToPadding(false);
        this.L.setHorizontalScrollBarEnabled(false);
        this.L.setVerticalScrollBarEnabled(false);
        this.L.setItemAnimator(null);
        this.L.setLayoutAnimation(null);
        ag9 ag9Var2 = this.L;
        sh8 sh8Var = new sh8(4);
        this.N = sh8Var;
        ag9Var2.setLayoutManager(sh8Var);
        this.N.O = new is1(this, (byte) 12);
        this.g0.addView(this.L, x2f.e(-1, -1, 51));
        ag9 ag9Var3 = this.L;
        t82 t82Var = new t82(this, context, (byte) 11);
        this.M = t82Var;
        ag9Var3.setAdapter(t82Var);
        xyb.H(this.L, i, null);
        this.L.setOnItemClickListener(new xk4(this, (byte) 19));
        if (this.I != 1) {
            this.L.setOnItemLongClickListener(new ph8(this, b));
        }
        fh9 fh9Var = new fh9(new t64(this));
        this.W = fh9Var;
        if (this.I != 1) {
            this.L.F.add(fh9Var);
        }
        do2 do2Var = new do2(context, getResourceProvider(), b);
        this.P = do2Var;
        do2Var.setAlpha(0.0f);
        this.P.setVisibility(8);
        tcb tcbVar = new tcb(context, this.P, 1, getResourceProvider());
        this.O = tcbVar;
        tcbVar.setAnimateLayoutChange(true);
        this.O.d.setTypeface(Typeface.DEFAULT);
        this.O.d.setTextSize(1, 16.0f);
        xyb.X(this.O.d, vxb.s6, getResourceProvider());
        this.O.addView(this.P, 0);
        tcb tcbVar2 = this.O;
        if (gu6Var != null) {
            tcbVar2.d.setText(fi6.M0(2131747826, null));
        } else {
            tcbVar2.d.setText(fi6.M0(2131747815, null));
        }
        this.O.e(false, false);
        this.g0.addView(this.O, x2f.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.L.setOnScrollListener(new wo7(this, b));
        if (gu6Var == null) {
            p0();
        }
        if (this.r0) {
            View view = new View(context);
            this.d0 = view;
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            this.d0.setTranslationY(bm.M(48.0f));
            this.g0.addView(this.d0, x2f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.a0 = frameLayout;
            xyb.h(i, null, frameLayout);
            this.a0.setVisibility(4);
            this.a0.setTranslationY(bm.M(48.0f));
            this.g0.addView(this.a0, x2f.e(-1, 48, 83));
            this.a0.setOnTouchListener(new y52((byte) 16));
            jx3 jx3Var = this.e0;
            if (jx3Var != null) {
                jx3Var.q();
            }
            byte b2 = 8;
            this.e0 = new jx3(context, this.g0, null, 1, false, null);
            this.e0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ij7.s1(wkc.t0).H0())});
            this.e0.setHint(fi6.M0(2131754447, null));
            this.e0.v();
            vw3 editText = this.e0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.a0.addView(this.e0, x2f.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.e0.setText(editable);
            }
            this.e0.getEditText().addTextChangedListener(new nm6(this, b2));
            byte b3 = 9;
            q86 q86Var = new q86(b3, context, this);
            this.b0 = q86Var;
            q86Var.setFocusable(true);
            this.b0.setFocusableInTouchMode(true);
            this.b0.setVisibility(4);
            this.b0.setScaleX(0.2f);
            this.b0.setScaleY(0.2f);
            this.b0.setAlpha(0.0f);
            this.g0.addView(this.b0, x2f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.f0 = new ImageView(context);
            this.f0.setBackgroundDrawable(vxb.f0(bm.M(56.0f), vxb.v0(null, vxb.M5, false), vxb.v0(null, vxb.N5, false)));
            this.f0.setImageResource(R.drawable.attach_send);
            this.f0.setImportantForAccessibility(2);
            xyb.s(this.f0, vxb.O5, null, PorterDuff.Mode.MULTIPLY);
            this.f0.setScaleType(ImageView.ScaleType.CENTER);
            this.f0.setOutlineProvider(new sj(b3));
            this.b0.addView(this.f0, x2f.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.f0.setOnClickListener(new zb7(this, (byte) 17));
            this.f0.setOnLongClickListener(new yt(this, b3));
            float M = bm.M(12.0f);
            TextPaint textPaint = this.i0;
            textPaint.setTextSize(M);
            textPaint.setTypeface(bm.o());
            wb wbVar = new wb((byte) 26, context, this);
            this.c0 = wbVar;
            wbVar.setAlpha(0.0f);
            this.c0.setScaleX(0.2f);
            this.c0.setScaleY(0.2f);
            this.g0.addView(this.c0, x2f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.U != 0) {
                this.e0.setVisibility(8);
            }
        }
        this.e = !(gu6Var == null && z && !z) && this.J;
        this.L.setEmptyView(this.O);
        ag9 ag9Var4 = this.L;
        ag9Var4.X1 = true;
        ag9Var4.Y1 = false;
        o0(0);
        return this.fragmentView;
    }

    public final void d0() {
        this.n.clear();
        t82 t82Var = this.M;
        if (t82Var != null) {
            t82Var.f();
        }
        this.O.e(false, true);
        i0();
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.s) {
            removeSelfFromStack(true);
        }
    }

    public final qg8 e0(int i) {
        int childCount = this.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.L.getChildAt(i2);
            if (childAt instanceof qg8) {
                qg8 qg8Var = (qg8) childAt;
                int intValue = ((Integer) qg8Var.getTag()).intValue();
                gu6 gu6Var = this.K;
                if (gu6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= gu6Var.e.size())) {
                    if (intValue == i) {
                        return qg8Var;
                    }
                }
            }
        }
        return null;
    }

    public final /* synthetic */ void f0(TLObject tLObject, boolean z) {
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        ij7.s1(this.currentAccount).k4(tL_contacts_resolvedPeer.users, false);
        ij7.s1(this.currentAccount).d4(tL_contacts_resolvedPeer.chats, false);
        wl7.a0(this.currentAccount).p1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
        String str = this.H;
        this.H = null;
        j0(str, "", z, false);
    }

    public final void g0(View view, Object obj) {
        boolean z = c0(-1, obj) == -1;
        if (view instanceof foa) {
            ((foa) view).b(this.c.contains(Integer.valueOf(((qu6) this.K.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        o0(z ? 1 : 2);
        this.t0.h();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.g0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, this.v0));
        arrayList.add(new zyb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, this.v0));
        arrayList.add(new zyb(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, this.w0));
        arrayList.add(new zyb(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, this.w0));
        arrayList.add(new zyb(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, this.x0));
        arrayList.add(new zyb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, this.w0));
        t7 t7Var = this.Q;
        arrayList.add(new zyb(t7Var != null ? t7Var.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, this.w0));
        arrayList.add(new zyb(this.L, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, this.v0));
        arrayList.add(new zyb(this.L, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.R9));
        return arrayList;
    }

    public final void h0(EditTextBoldCursor editTextBoldCursor) {
        if (editTextBoldCursor.getText().length() == 0) {
            return;
        }
        String obj = editTextBoldCursor.getText().toString();
        this.f.clear();
        this.h.clear();
        this.s = true;
        j0(obj, "", this.a, true);
        this.w = obj;
        if (obj.length() == 0) {
            this.w = null;
            this.O.d.setText(fi6.M0(2131747815, null));
        } else {
            this.O.d.setText(fi6.a0("NoResultFoundFor", null, 2131747812, this.w));
        }
        p0();
    }

    public final void i0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(ms9.j(i, "recent"), (String) this.n.get(i));
        }
        edit.commit();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return bm.B(vxb.v0(null, vxb.U6, false)) > 0.721f;
    }

    public final void j0(String str, String str2, boolean z, boolean z2) {
        if (this.r) {
            this.r = false;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
                this.y = 0;
            }
        }
        this.H = str;
        this.r = true;
        ij7 s1 = ij7.s1(this.currentAccount);
        ij7 s12 = ij7.s1(this.currentAccount);
        TLObject c2 = s1.c2(z ? s12.r3 : s12.s3);
        if (!(c2 instanceof TLRPC.User)) {
            if (!z2 || this.G) {
                return;
            }
            this.G = true;
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            ij7 s13 = ij7.s1(this.currentAccount);
            tL_contacts_resolveUsername.username = z ? s13.r3 : s13.s3;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_contacts_resolveUsername, new fa1((byte) 10, this, z));
            return;
        }
        TLRPC.User user = (TLRPC.User) c2;
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        tL_messages_getInlineBotResults.query = str == null ? "" : str;
        tL_messages_getInlineBotResults.bot = ij7.s1(this.currentAccount).q1(user);
        tL_messages_getInlineBotResults.offset = str2;
        gw1 gw1Var = this.V;
        if (gw1Var != null) {
            long a = gw1Var.a();
            if (ri3.B(a)) {
                tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tL_messages_getInlineBotResults.peer = getMessagesController().j1(a);
            }
        } else {
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        }
        int i = this.E + 1;
        this.E = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getInlineBotResults, new xg7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    public final void k0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (hashMap.isEmpty() || this.t0 == null || this.T) {
            return;
        }
        jx3 jx3Var = this.e0;
        if (jx3Var != null && jx3Var.a.length() > 0) {
            Object obj = hashMap.get(this.c.get(0));
            if (obj instanceof qu6) {
                ((qu6) obj).a = this.e0.getText().toString();
            } else if (obj instanceof uu6) {
                ((uu6) obj).I = this.e0.getText().toString();
            }
        }
        this.T = true;
        this.t0.l(i, false, z);
        if (this.U != 2) {
            uh8 uh8Var = this.t0;
            if (uh8Var == null || uh8Var.e()) {
                finishFragment();
            }
        }
    }

    public final void l0(int i, boolean z) {
        this.I = i;
        this.J = z;
        if (i <= 0 || !this.a) {
            return;
        }
        this.I = 1;
    }

    public final boolean m0(boolean z, boolean z2) {
        if (this.e0 != null) {
            if (z != (this.a0.getTag() != null)) {
                AnimatorSet animatorSet = this.l0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                this.a0.setTag(z ? 1 : null);
                if (this.e0.getEditText().isFocused()) {
                    bm.w1(this.e0.getEditText());
                }
                this.e0.m(true);
                if (z) {
                    this.a0.setVisibility(0);
                    this.b0.setVisibility(0);
                }
                if (!z2) {
                    this.b0.setScaleX(z ? 1.0f : 0.2f);
                    this.b0.setScaleY(z ? 1.0f : 0.2f);
                    this.b0.setAlpha(z ? 1.0f : 0.0f);
                    this.c0.setScaleX(z ? 1.0f : 0.2f);
                    this.c0.setScaleY(z ? 1.0f : 0.2f);
                    this.c0.setAlpha(z ? 1.0f : 0.0f);
                    this.a0.setTranslationY(z ? 0.0f : bm.M(48.0f));
                    this.d0.setTranslationY(z ? 0.0f : bm.M(48.0f));
                    if (!z) {
                        this.a0.setVisibility(4);
                        this.b0.setVisibility(4);
                    }
                    return true;
                }
                this.l0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                q86 q86Var = this.b0;
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(q86Var, (Property<q86, Float>) property, z ? 1.0f : 0.2f));
                q86 q86Var2 = this.b0;
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(q86Var2, (Property<q86, Float>) property2, z ? 1.0f : 0.2f));
                q86 q86Var3 = this.b0;
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(q86Var3, (Property<q86, Float>) property3, z ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<wb, Float>) property, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<wb, Float>) property2, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<wb, Float>) property3, z ? 1.0f : 0.0f));
                FrameLayout frameLayout = this.a0;
                Property property4 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property4, z ? 0.0f : bm.M(48.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.d0, (Property<View, Float>) property4, z ? 0.0f : bm.M(48.0f)));
                this.l0.playTogether(arrayList);
                this.l0.setInterpolator(new DecelerateInterpolator());
                this.l0.setDuration(180L);
                this.l0.addListener(new dj4((byte) 21, this, z));
                this.l0.start();
                return true;
            }
        }
        return false;
    }

    public final void n0() {
        if (this.e) {
            int childCount = this.L.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.L.getChildAt(i);
                boolean z = childAt instanceof qg8;
                gu6 gu6Var = this.K;
                ArrayList arrayList = this.c;
                if (z) {
                    qg8 qg8Var = (qg8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    if (gu6Var != null) {
                        qg8Var.setNum(this.e ? arrayList.indexOf(Integer.valueOf(((qu6) gu6Var.e.get(num.intValue())).C)) : -1);
                    } else {
                        qg8Var.setNum(this.e ? arrayList.indexOf(((uu6) this.f.get(num.intValue())).B) : -1);
                    }
                } else if (childAt instanceof foa) {
                    ((foa) childAt).b(arrayList.indexOf(Integer.valueOf(((qu6) gu6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0, false);
                }
            }
        }
    }

    public final void o0(int i) {
        int size = this.b.size();
        wb wbVar = this.c0;
        if (size == 0) {
            wbVar.setPivotX(0.0f);
            this.c0.setPivotY(0.0f);
            m0(false, i != 0);
            return;
        }
        wbVar.invalidate();
        if (m0(true, i != 0) || i == 0) {
            this.c0.setPivotX(0.0f);
            this.c0.setPivotY(0.0f);
            return;
        }
        this.c0.setPivotX(bm.M(21.0f));
        this.c0.setPivotY(bm.M(12.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.c0, (Property<wb, Float>) View.SCALE_X, i == 1 ? 1.1f : 0.9f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<wb, Float>) View.SCALE_Y, i == 1 ? 1.1f : 0.9f, 1.0f));
        animatorSet.setInterpolator(new OvershootInterpolator());
        animatorSet.setDuration(180L);
        animatorSet.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        jx3 jx3Var = this.e0;
        if (jx3Var == null || !jx3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        jx3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ov7.f(this.currentAccount).b(this, ov7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ov7.f(this.currentAccount).n(this, ov7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        jx3 jx3Var = this.e0;
        if (jx3Var != null) {
            jx3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        ag9 ag9Var = this.L;
        if (ag9Var == null) {
            return;
        }
        if (!this.e0.e) {
            ag9Var.setTranslationY(f);
        } else {
            this.fragmentView.setTranslationY(f);
            this.L.setTranslationY(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.M;
        if (t82Var != null) {
            t82Var.f();
        }
        jx3 jx3Var = this.e0;
        if (jx3Var != null) {
            jx3Var.v();
        }
        t7 t7Var = this.Q;
        if (t7Var != null) {
            t7Var.G(true);
            if (!TextUtils.isEmpty(this.q0)) {
                this.Q.P(this.q0, false);
                this.q0 = null;
                h0(this.Q.getSearchField());
            }
            getParentActivity().getWindow().setSoftInputMode(32);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        t7 t7Var;
        if (!z || (t7Var = this.Q) == null) {
            return;
        }
        bm.H3(t7Var.getSearchField());
    }

    public final void p0() {
        String str;
        t82 t82Var = this.M;
        if (t82Var != null) {
            t82Var.f();
        }
        if (this.r || (this.n.size() > 0 && ((str = this.w) == null || TextUtils.isEmpty(str)))) {
            this.O.e(true, true);
        } else {
            this.O.e(false, true);
        }
    }
}
