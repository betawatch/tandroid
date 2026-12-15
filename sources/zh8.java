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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zh8 extends e implements nv7 {
    public int E;
    public final boolean F;
    public boolean G;
    public String H;
    public int I;
    public boolean J;
    public final iu6 K;
    public dg9 L;
    public t82 M;
    public vh8 N;
    public wcb O;
    public do2 P;
    public t7 Q;
    public c8 R;
    public int S;
    public boolean T;
    public final byte U;
    public final gw1 V;
    public ih9 W;
    public byte X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public FrameLayout a0;
    public final HashMap b;
    public s86 b0;
    public final ArrayList c;
    public wb c0;
    public Editable d;
    public View d0;
    public boolean e;
    public lx3 e0;
    public final ArrayList f;
    public ImageView f0;
    public uh8 g0;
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
    public xh8 t0;
    public yh8 u0;
    public final int v0;
    public String w;
    public final int w0;
    public String x;
    public final int x0;
    public int y;
    public final th8 y0;

    /* JADX WARN: Multi-variable type inference failed */
    public zh8(int i, iu6 iu6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, gw1 gw1Var, boolean z2) {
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
        this.y0 = new th8(this);
        this.K = iu6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.U = i2;
        this.V = gw1Var;
        this.F = z;
        this.s0 = z2;
        if (iu6Var == null) {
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
            this.v0 = cyb.dh;
            this.w0 = cyb.Qg;
            this.x0 = cyb.Rg;
        } else {
            this.v0 = cyb.b5;
            this.w0 = cyb.d5;
            this.x0 = cyb.C5;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.X9));
    }

    public final int c0(int i, Object obj) {
        boolean z = obj instanceof tu6;
        Object valueOf = z ? Integer.valueOf(((tu6) obj).C) : obj instanceof xu6 ? ((xu6) obj).B : null;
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
                ((tu6) obj).e();
            } else if (obj instanceof xu6) {
                ((xu6) obj).e();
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
        ezb.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.w0;
        ezb.l(aVar2, 5, i2, null);
        ezb.l(this.actionBar, 1, i2, null);
        byte b = 3;
        ezb.l(this.actionBar, 3, this.x0, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        iu6 iu6Var = this.K;
        if (iu6Var != null) {
            this.actionBar.setTitle(iu6Var.c);
        } else if (!z) {
            this.actionBar.setTitle(hi6.M0(2131745401, null));
        } else if (z) {
            this.actionBar.setTitle(hi6.M0(2131745404, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new ny5(this, (byte) 20));
        if (this.m0) {
            t7 a = this.actionBar.x().a(0, R.drawable.ic_ab_other);
            a.setSubMenuDelegate(new xl4((Object) this, (byte) 25));
            this.R = a.e(1, R.drawable.msg_list, hi6.M0(2131744979, null));
            a.e(2, R.drawable.msg_openin, hi6.M0(2131747438, null));
        }
        if (iu6Var == null) {
            t7 a2 = this.actionBar.x().a(0, R.drawable.outline_header_search);
            a2.N();
            a2.I = new ln0(this);
            this.Q = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            ezb.X(searchField, i2, null);
            ezb.v(searchField, i2, null);
            ezb.D(searchField, cyb.Ge, null);
            if (!z) {
                this.Q.setSearchFieldHint(hi6.M0(2131745401, null));
            } else if (z) {
                this.Q.setSearchFieldHint(hi6.M0(2131745404, null));
            }
        }
        uh8 uh8Var = new uh8(this, context);
        this.g0 = uh8Var;
        ezb.h(i, null, uh8Var);
        this.fragmentView = this.g0;
        dg9 dg9Var = new dg9(context, null);
        this.L = dg9Var;
        dg9Var.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(50.0f));
        this.L.setClipToPadding(false);
        this.L.setHorizontalScrollBarEnabled(false);
        this.L.setVerticalScrollBarEnabled(false);
        this.L.setItemAnimator(null);
        this.L.setLayoutAnimation(null);
        dg9 dg9Var2 = this.L;
        vh8 vh8Var = new vh8(4);
        this.N = vh8Var;
        dg9Var2.setLayoutManager(vh8Var);
        this.N.O = new is1(this, (byte) 12);
        this.g0.addView(this.L, h3f.e(-1, -1, 51));
        dg9 dg9Var3 = this.L;
        t82 t82Var = new t82(this, context, (byte) 11);
        this.M = t82Var;
        dg9Var3.setAdapter(t82Var);
        ezb.H(this.L, i, null);
        this.L.setOnItemClickListener(new zk4(this, (byte) 19));
        if (this.I != 1) {
            this.L.setOnItemLongClickListener(new sh8(this, b));
        }
        ih9 ih9Var = new ih9(new v64(this));
        this.W = ih9Var;
        if (this.I != 1) {
            this.L.F.add(ih9Var);
        }
        do2 do2Var = new do2(context, getResourceProvider(), b);
        this.P = do2Var;
        do2Var.setAlpha(0.0f);
        this.P.setVisibility(8);
        wcb wcbVar = new wcb(context, this.P, 1, getResourceProvider());
        this.O = wcbVar;
        wcbVar.setAnimateLayoutChange(true);
        this.O.d.setTypeface(Typeface.DEFAULT);
        this.O.d.setTextSize(1, 16.0f);
        ezb.X(this.O.d, cyb.s6, getResourceProvider());
        this.O.addView(this.P, 0);
        wcb wcbVar2 = this.O;
        if (iu6Var != null) {
            wcbVar2.d.setText(hi6.M0(2131747826, null));
        } else {
            wcbVar2.d.setText(hi6.M0(2131747815, null));
        }
        this.O.e(false, false);
        this.g0.addView(this.O, h3f.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.L.setOnScrollListener(new zo7(this, b));
        if (iu6Var == null) {
            p0();
        }
        if (this.r0) {
            View view = new View(context);
            this.d0 = view;
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            this.d0.setTranslationY(bm.M(48.0f));
            this.g0.addView(this.d0, h3f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.a0 = frameLayout;
            ezb.h(i, null, frameLayout);
            this.a0.setVisibility(4);
            this.a0.setTranslationY(bm.M(48.0f));
            this.g0.addView(this.a0, h3f.e(-1, 48, 83));
            this.a0.setOnTouchListener(new y52((byte) 16));
            lx3 lx3Var = this.e0;
            if (lx3Var != null) {
                lx3Var.q();
            }
            byte b2 = 8;
            this.e0 = new lx3(context, this.g0, null, 1, false, null);
            this.e0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(lj7.s1(dlc.t0).H0())});
            this.e0.setHint(hi6.M0(2131754447, null));
            this.e0.v();
            xw3 editText = this.e0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.a0.addView(this.e0, h3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.e0.setText(editable);
            }
            this.e0.getEditText().addTextChangedListener(new pm6(this, b2));
            byte b3 = 9;
            s86 s86Var = new s86(b3, context, this);
            this.b0 = s86Var;
            s86Var.setFocusable(true);
            this.b0.setFocusableInTouchMode(true);
            this.b0.setVisibility(4);
            this.b0.setScaleX(0.2f);
            this.b0.setScaleY(0.2f);
            this.b0.setAlpha(0.0f);
            this.g0.addView(this.b0, h3f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.f0 = new ImageView(context);
            this.f0.setBackgroundDrawable(cyb.f0(bm.M(56.0f), cyb.v0(null, cyb.M5, false), cyb.v0(null, cyb.N5, false)));
            this.f0.setImageResource(R.drawable.attach_send);
            this.f0.setImportantForAccessibility(2);
            ezb.s(this.f0, cyb.O5, null, PorterDuff.Mode.MULTIPLY);
            this.f0.setScaleType(ImageView.ScaleType.CENTER);
            this.f0.setOutlineProvider(new sj(b3));
            this.b0.addView(this.f0, h3f.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.f0.setOnClickListener(new dc7(this, (byte) 17));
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
            this.g0.addView(this.c0, h3f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.U != 0) {
                this.e0.setVisibility(8);
            }
        }
        this.e = !(iu6Var == null && z && !z) && this.J;
        this.L.setEmptyView(this.O);
        dg9 dg9Var4 = this.L;
        dg9Var4.X1 = true;
        dg9Var4.Y1 = false;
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

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.s) {
            removeSelfFromStack(true);
        }
    }

    public final tg8 e0(int i) {
        int childCount = this.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.L.getChildAt(i2);
            if (childAt instanceof tg8) {
                tg8 tg8Var = (tg8) childAt;
                int intValue = ((Integer) tg8Var.getTag()).intValue();
                iu6 iu6Var = this.K;
                if (iu6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= iu6Var.e.size())) {
                    if (intValue == i) {
                        return tg8Var;
                    }
                }
            }
        }
        return null;
    }

    public final /* synthetic */ void f0(TLObject tLObject, boolean z) {
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        lj7.s1(this.currentAccount).k4(tL_contacts_resolvedPeer.users, false);
        lj7.s1(this.currentAccount).d4(tL_contacts_resolvedPeer.chats, false);
        zl7.a0(this.currentAccount).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
        String str = this.H;
        this.H = null;
        j0(str, "", z, false);
    }

    public final void g0(View view, Object obj) {
        boolean z = c0(-1, obj) == -1;
        if (view instanceof ioa) {
            ((ioa) view).b(this.c.contains(Integer.valueOf(((tu6) this.K.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        o0(z ? 1 : 2);
        this.t0.h();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.g0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, this.v0));
        arrayList.add(new gzb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, this.v0));
        arrayList.add(new gzb(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, this.w0));
        arrayList.add(new gzb(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, this.w0));
        arrayList.add(new gzb(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, this.x0));
        arrayList.add(new gzb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, this.w0));
        t7 t7Var = this.Q;
        arrayList.add(new gzb(t7Var != null ? t7Var.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, this.w0));
        arrayList.add(new gzb(this.L, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, this.v0));
        arrayList.add(new gzb(this.L, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.R9));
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
            this.O.d.setText(hi6.M0(2131747815, null));
        } else {
            this.O.d.setText(hi6.a0("NoResultFoundFor", null, 2131747812, this.w));
        }
        p0();
    }

    public final void i0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(ps9.j(i, "recent"), (String) this.n.get(i));
        }
        edit.commit();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return bm.B(cyb.v0(null, cyb.U6, false)) > 0.721f;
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
        lj7 s1 = lj7.s1(this.currentAccount);
        lj7 s12 = lj7.s1(this.currentAccount);
        TLObject c2 = s1.c2(z ? s12.r3 : s12.s3);
        if (!(c2 instanceof TLRPC.User)) {
            if (!z2 || this.G) {
                return;
            }
            this.G = true;
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            lj7 s13 = lj7.s1(this.currentAccount);
            tL_contacts_resolveUsername.username = z ? s13.r3 : s13.s3;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_contacts_resolveUsername, new fa1((byte) 10, this, z));
            return;
        }
        TLRPC.User user = (TLRPC.User) c2;
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        tL_messages_getInlineBotResults.query = str == null ? "" : str;
        tL_messages_getInlineBotResults.bot = lj7.s1(this.currentAccount).q1(user);
        tL_messages_getInlineBotResults.offset = str2;
        gw1 gw1Var = this.V;
        if (gw1Var != null) {
            long a = gw1Var.a();
            if (si3.B(a)) {
                tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tL_messages_getInlineBotResults.peer = getMessagesController().j1(a);
            }
        } else {
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        }
        int i = this.E + 1;
        this.E = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getInlineBotResults, new ah7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    public final void k0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (hashMap.isEmpty() || this.t0 == null || this.T) {
            return;
        }
        lx3 lx3Var = this.e0;
        if (lx3Var != null && lx3Var.a.length() > 0) {
            Object obj = hashMap.get(this.c.get(0));
            if (obj instanceof tu6) {
                ((tu6) obj).a = this.e0.getText().toString();
            } else if (obj instanceof xu6) {
                ((xu6) obj).I = this.e0.getText().toString();
            }
        }
        this.T = true;
        this.t0.l(i, false, z);
        if (this.U != 2) {
            xh8 xh8Var = this.t0;
            if (xh8Var == null || xh8Var.e()) {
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
                s86 s86Var = this.b0;
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(s86Var, (Property<s86, Float>) property, z ? 1.0f : 0.2f));
                s86 s86Var2 = this.b0;
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(s86Var2, (Property<s86, Float>) property2, z ? 1.0f : 0.2f));
                s86 s86Var3 = this.b0;
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(s86Var3, (Property<s86, Float>) property3, z ? 1.0f : 0.0f));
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
                this.l0.addListener(new fj4((byte) 21, this, z));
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
                boolean z = childAt instanceof tg8;
                iu6 iu6Var = this.K;
                ArrayList arrayList = this.c;
                if (z) {
                    tg8 tg8Var = (tg8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    if (iu6Var != null) {
                        tg8Var.setNum(this.e ? arrayList.indexOf(Integer.valueOf(((tu6) iu6Var.e.get(num.intValue())).C)) : -1);
                    } else {
                        tg8Var.setNum(this.e ? arrayList.indexOf(((xu6) this.f.get(num.intValue())).B) : -1);
                    }
                } else if (childAt instanceof ioa) {
                    ((ioa) childAt).b(arrayList.indexOf(Integer.valueOf(((tu6) iu6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0, false);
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
        lx3 lx3Var = this.e0;
        if (lx3Var == null || !lx3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        lx3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rv7.f(this.currentAccount).b(this, rv7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        rv7.f(this.currentAccount).n(this, rv7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        lx3 lx3Var = this.e0;
        if (lx3Var != null) {
            lx3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        dg9 dg9Var = this.L;
        if (dg9Var == null) {
            return;
        }
        if (!this.e0.e) {
            dg9Var.setTranslationY(f);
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
        lx3 lx3Var = this.e0;
        if (lx3Var != null) {
            lx3Var.v();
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
