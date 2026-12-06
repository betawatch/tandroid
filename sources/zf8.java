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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zf8 extends e implements ut7 {
    public int E;
    public final boolean F;
    public boolean G;
    public String H;
    public int I;
    public boolean J;
    public final ss6 K;
    public ce9 L;
    public v30 M;
    public vf8 N;
    public pab O;
    public mn2 P;
    public t7 Q;
    public c8 R;
    public int S;
    public boolean T;
    public final byte U;
    public final gw1 V;
    public if9 W;
    public byte X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public FrameLayout a0;
    public final HashMap b;
    public p66 b0;
    public final ArrayList c;
    public vb c0;
    public Editable d;
    public View d0;
    public boolean e;
    public tw3 e0;
    public final ArrayList f;
    public ImageView f0;
    public uf8 g0;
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
    public xf8 t0;
    public yf8 u0;
    public final int v0;
    public String w;
    public final int w0;
    public String x;
    public final int x0;
    public int y;
    public final tf8 y0;

    /* JADX WARN: Multi-variable type inference failed */
    public zf8(int i, ss6 ss6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, gw1 gw1Var, boolean z2) {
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
        this.y0 = new tf8(this);
        this.K = ss6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.U = i2;
        this.V = gw1Var;
        this.F = z;
        this.s0 = z2;
        if (ss6Var == null) {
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
            this.v0 = svb.jh;
            this.w0 = svb.Wg;
            this.x0 = svb.Xg;
        } else {
            this.v0 = svb.h5;
            this.w0 = svb.j5;
            this.x0 = svb.I5;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.da));
    }

    public final int b0(int i, Object obj) {
        boolean z = obj instanceof ct6;
        Object valueOf = z ? Integer.valueOf(((ct6) obj).C) : obj instanceof gt6 ? ((gt6) obj).B : null;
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
            m0();
        }
        if (i >= 0) {
            if (z) {
                ((ct6) obj).e();
            } else if (obj instanceof gt6) {
                ((gt6) obj).e();
            }
            this.y0.X(i);
        }
        return indexOf;
    }

    public final void c0() {
        this.n.clear();
        v30 v30Var = this.M;
        if (v30Var != null) {
            v30Var.f();
        }
        this.O.e(false, true);
        h0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.Z = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.v0;
        qwb.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.w0;
        qwb.l(aVar2, 5, i2, null);
        qwb.l(this.actionBar, 1, i2, null);
        byte b = 3;
        qwb.l(this.actionBar, 3, this.x0, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        ss6 ss6Var = this.K;
        if (ss6Var != null) {
            this.actionBar.setTitle(ss6Var.c);
        } else if (!z) {
            this.actionBar.setTitle(fg6.M0(2131745434, null));
        } else if (z) {
            this.actionBar.setTitle(fg6.M0(2131745437, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 20));
        byte b2 = 2;
        if (this.m0) {
            t7 a = this.actionBar.x().a(0, R.drawable.ic_ab_other);
            a.setSubMenuDelegate(new xu4((Object) this, (byte) 21));
            this.R = a.e(1, R.drawable.msg_list, fg6.M0(2131745018, null));
            a.e(2, R.drawable.msg_openin, fg6.M0(2131747471, null));
        }
        if (ss6Var == null) {
            t7 a2 = this.actionBar.x().a(0, R.drawable.outline_header_search);
            a2.N();
            a2.I = new fn0(this);
            this.Q = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            qwb.X(searchField, i2, null);
            qwb.v(searchField, i2, null);
            qwb.D(searchField, svb.Me, null);
            if (!z) {
                this.Q.setSearchFieldHint(fg6.M0(2131745434, null));
            } else if (z) {
                this.Q.setSearchFieldHint(fg6.M0(2131745437, null));
            }
        }
        uf8 uf8Var = new uf8(this, context);
        this.g0 = uf8Var;
        qwb.h(i, null, uf8Var);
        this.fragmentView = this.g0;
        ce9 ce9Var = new ce9(context, null);
        this.L = ce9Var;
        ce9Var.setPadding(ul.M(2.0f), ul.M(2.0f), ul.M(2.0f), ul.M(50.0f));
        this.L.setClipToPadding(false);
        this.L.setHorizontalScrollBarEnabled(false);
        this.L.setVerticalScrollBarEnabled(false);
        this.L.setItemAnimator(null);
        this.L.setLayoutAnimation(null);
        ce9 ce9Var2 = this.L;
        vf8 vf8Var = new vf8(4);
        this.N = vf8Var;
        ce9Var2.setLayoutManager(vf8Var);
        byte b3 = 12;
        this.N.O = new gs1(this, b3);
        this.g0.addView(this.L, n0f.e(-1, -1, 51));
        ce9 ce9Var3 = this.L;
        v30 v30Var = new v30(this, context, b3);
        this.M = v30Var;
        ce9Var3.setAdapter(v30Var);
        qwb.H(this.L, i, null);
        this.L.setOnItemClickListener(new hk4(this, (byte) 18));
        if (this.I != 1) {
            this.L.setOnItemLongClickListener(new sf8(this, b));
        }
        if9 if9Var = new if9(new pm4(this));
        this.W = if9Var;
        if (this.I != 1) {
            this.L.F.add(if9Var);
        }
        mn2 mn2Var = new mn2(context, getResourceProvider(), b);
        this.P = mn2Var;
        mn2Var.setAlpha(0.0f);
        this.P.setVisibility(8);
        pab pabVar = new pab(context, this.P, 1, getResourceProvider());
        this.O = pabVar;
        pabVar.setAnimateLayoutChange(true);
        this.O.d.setTypeface(Typeface.DEFAULT);
        this.O.d.setTextSize(1, 16.0f);
        qwb.X(this.O.d, svb.y6, getResourceProvider());
        this.O.addView(this.P, 0);
        pab pabVar2 = this.O;
        if (ss6Var != null) {
            pabVar2.d.setText(fg6.M0(2131747859, null));
        } else {
            pabVar2.d.setText(fg6.M0(2131747848, null));
        }
        this.O.e(false, false);
        this.g0.addView(this.O, n0f.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.L.setOnScrollListener(new wr7(this, b2));
        if (ss6Var == null) {
            o0();
        }
        if (this.r0) {
            View view = new View(context);
            this.d0 = view;
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            this.d0.setTranslationY(ul.M(48.0f));
            this.g0.addView(this.d0, n0f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.a0 = frameLayout;
            qwb.h(i, null, frameLayout);
            this.a0.setVisibility(4);
            this.a0.setTranslationY(ul.M(48.0f));
            this.g0.addView(this.a0, n0f.e(-1, 48, 83));
            this.a0.setOnTouchListener(new i12((byte) 20));
            tw3 tw3Var = this.e0;
            if (tw3Var != null) {
                tw3Var.q();
            }
            this.e0 = new tw3(context, this.g0, null, 1, false, null);
            this.e0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(qh7.s1(uic.t0).H0())});
            this.e0.setHint(fg6.M0(2131754447, null));
            this.e0.v();
            fw3 editText = this.e0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.a0.addView(this.e0, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.e0.setText(editable);
            }
            this.e0.getEditText().addTextChangedListener(new fm6(this, (byte) 6));
            byte b4 = 9;
            p66 p66Var = new p66(b4, context, this);
            this.b0 = p66Var;
            p66Var.setFocusable(true);
            this.b0.setFocusableInTouchMode(true);
            this.b0.setVisibility(4);
            this.b0.setScaleX(0.2f);
            this.b0.setScaleY(0.2f);
            this.b0.setAlpha(0.0f);
            this.g0.addView(this.b0, n0f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.f0 = new ImageView(context);
            this.f0.setBackgroundDrawable(svb.h0(ul.M(56.0f), svb.x0(null, svb.S5, false), svb.x0(null, svb.T5, false)));
            this.f0.setImageResource(R.drawable.attach_send);
            this.f0.setImportantForAccessibility(2);
            qwb.s(this.f0, svb.U5, null, PorterDuff.Mode.MULTIPLY);
            this.f0.setScaleType(ImageView.ScaleType.CENTER);
            this.f0.setOutlineProvider(new mj(b4));
            this.b0.addView(this.f0, n0f.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.f0.setOnClickListener(new os7(this, (byte) 14));
            this.f0.setOnLongClickListener(new rt(this, b4));
            float M = ul.M(12.0f);
            TextPaint textPaint = this.i0;
            textPaint.setTextSize(M);
            textPaint.setTypeface(ul.o());
            vb vbVar = new vb((byte) 26, context, this);
            this.c0 = vbVar;
            vbVar.setAlpha(0.0f);
            this.c0.setScaleX(0.2f);
            this.c0.setScaleY(0.2f);
            this.g0.addView(this.c0, n0f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.U != 0) {
                this.e0.setVisibility(8);
            }
        }
        this.e = !(ss6Var == null && z && !z) && this.J;
        this.L.setEmptyView(this.O);
        ce9 ce9Var4 = this.L;
        ce9Var4.X1 = true;
        ce9Var4.Y1 = false;
        n0(0);
        return this.fragmentView;
    }

    public final se8 d0(int i) {
        int childCount = this.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.L.getChildAt(i2);
            if (childAt instanceof se8) {
                se8 se8Var = (se8) childAt;
                int intValue = ((Integer) se8Var.getTag()).intValue();
                ss6 ss6Var = this.K;
                if (ss6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= ss6Var.e.size())) {
                    if (intValue == i) {
                        return se8Var;
                    }
                }
            }
        }
        return null;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.s) {
            removeSelfFromStack(true);
        }
    }

    public final /* synthetic */ void e0(TLObject tLObject, boolean z) {
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        qh7.s1(this.currentAccount).k4(tL_contacts_resolvedPeer.users, false);
        qh7.s1(this.currentAccount).d4(tL_contacts_resolvedPeer.chats, false);
        gk7.a0(this.currentAccount).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
        String str = this.H;
        this.H = null;
        i0(str, "", z, false);
    }

    public final void f0(View view, Object obj) {
        boolean z = b0(-1, obj) == -1;
        if (view instanceof hma) {
            ((hma) view).b(this.c.contains(Integer.valueOf(((ct6) this.K.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        n0(z ? 1 : 2);
        this.t0.g();
    }

    public final void g0(EditTextBoldCursor editTextBoldCursor) {
        if (editTextBoldCursor.getText().length() == 0) {
            return;
        }
        String obj = editTextBoldCursor.getText().toString();
        this.f.clear();
        this.h.clear();
        this.s = true;
        i0(obj, "", this.a, true);
        this.w = obj;
        if (obj.length() == 0) {
            this.w = null;
            this.O.d.setText(fg6.M0(2131747848, null));
        } else {
            this.O.d.setText(fg6.a0("NoResultFoundFor", null, 2131747845, this.w));
        }
        o0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.g0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, this.v0));
        arrayList.add(new swb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, this.v0));
        arrayList.add(new swb(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, this.w0));
        arrayList.add(new swb(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, this.w0));
        arrayList.add(new swb(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, this.x0));
        arrayList.add(new swb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, this.w0));
        t7 t7Var = this.Q;
        arrayList.add(new swb(t7Var != null ? t7Var.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, this.w0));
        arrayList.add(new swb(this.L, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, this.v0));
        arrayList.add(new swb(this.L, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.X9));
        return arrayList;
    }

    public final void h0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(to9.k(i, "recent"), (String) this.n.get(i));
        }
        edit.commit();
    }

    public final void i0(String str, String str2, boolean z, boolean z2) {
        if (this.r) {
            this.r = false;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
                this.y = 0;
            }
        }
        this.H = str;
        this.r = true;
        qh7 s1 = qh7.s1(this.currentAccount);
        qh7 s12 = qh7.s1(this.currentAccount);
        TLObject c2 = s1.c2(z ? s12.r3 : s12.s3);
        if (!(c2 instanceof TLRPC.User)) {
            if (!z2 || this.G) {
                return;
            }
            this.G = true;
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            qh7 s13 = qh7.s1(this.currentAccount);
            tL_contacts_resolveUsername.username = z ? s13.r3 : s13.s3;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_contacts_resolveUsername, new w91((byte) 10, this, z));
            return;
        }
        TLRPC.User user = (TLRPC.User) c2;
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        tL_messages_getInlineBotResults.query = str == null ? "" : str;
        tL_messages_getInlineBotResults.bot = qh7.s1(this.currentAccount).q1(user);
        tL_messages_getInlineBotResults.offset = str2;
        gw1 gw1Var = this.V;
        if (gw1Var != null) {
            long a = gw1Var.a();
            if (ai3.B(a)) {
                tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tL_messages_getInlineBotResults.peer = getMessagesController().j1(a);
            }
        } else {
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        }
        int i = this.E + 1;
        this.E = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getInlineBotResults, new if7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return ul.B(svb.x0(null, svb.a7, false)) > 0.721f;
    }

    public final void j0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (hashMap.isEmpty() || this.t0 == null || this.T) {
            return;
        }
        tw3 tw3Var = this.e0;
        if (tw3Var != null && tw3Var.a.length() > 0) {
            Object obj = hashMap.get(this.c.get(0));
            if (obj instanceof ct6) {
                ((ct6) obj).a = this.e0.getText().toString();
            } else if (obj instanceof gt6) {
                ((gt6) obj).I = this.e0.getText().toString();
            }
        }
        this.T = true;
        this.t0.q(i, false, z);
        if (this.U != 2) {
            xf8 xf8Var = this.t0;
            if (xf8Var == null || xf8Var.e()) {
                finishFragment();
            }
        }
    }

    public final void k0(int i, boolean z) {
        this.I = i;
        this.J = z;
        if (i <= 0 || !this.a) {
            return;
        }
        this.I = 1;
    }

    public final boolean l0(boolean z, boolean z2) {
        if (this.e0 != null) {
            if (z != (this.a0.getTag() != null)) {
                AnimatorSet animatorSet = this.l0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                this.a0.setTag(z ? 1 : null);
                if (this.e0.getEditText().isFocused()) {
                    ul.v1(this.e0.getEditText());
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
                    this.a0.setTranslationY(z ? 0.0f : ul.M(48.0f));
                    this.d0.setTranslationY(z ? 0.0f : ul.M(48.0f));
                    if (!z) {
                        this.a0.setVisibility(4);
                        this.b0.setVisibility(4);
                    }
                    return true;
                }
                this.l0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                p66 p66Var = this.b0;
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(p66Var, (Property<p66, Float>) property, z ? 1.0f : 0.2f));
                p66 p66Var2 = this.b0;
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(p66Var2, (Property<p66, Float>) property2, z ? 1.0f : 0.2f));
                p66 p66Var3 = this.b0;
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(p66Var3, (Property<p66, Float>) property3, z ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<vb, Float>) property, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<vb, Float>) property2, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<vb, Float>) property3, z ? 1.0f : 0.0f));
                FrameLayout frameLayout = this.a0;
                Property property4 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property4, z ? 0.0f : ul.M(48.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.d0, (Property<View, Float>) property4, z ? 0.0f : ul.M(48.0f)));
                this.l0.playTogether(arrayList);
                this.l0.setInterpolator(new DecelerateInterpolator());
                this.l0.setDuration(180L);
                this.l0.addListener(new oi4((byte) 21, this, z));
                this.l0.start();
                return true;
            }
        }
        return false;
    }

    public final void m0() {
        if (this.e) {
            int childCount = this.L.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.L.getChildAt(i);
                boolean z = childAt instanceof se8;
                ss6 ss6Var = this.K;
                ArrayList arrayList = this.c;
                if (z) {
                    se8 se8Var = (se8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    if (ss6Var != null) {
                        se8Var.setNum(this.e ? arrayList.indexOf(Integer.valueOf(((ct6) ss6Var.e.get(num.intValue())).C)) : -1);
                    } else {
                        se8Var.setNum(this.e ? arrayList.indexOf(((gt6) this.f.get(num.intValue())).B) : -1);
                    }
                } else if (childAt instanceof hma) {
                    ((hma) childAt).b(arrayList.indexOf(Integer.valueOf(((ct6) ss6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0, false);
                }
            }
        }
    }

    public final void n0(int i) {
        int size = this.b.size();
        vb vbVar = this.c0;
        if (size == 0) {
            vbVar.setPivotX(0.0f);
            this.c0.setPivotY(0.0f);
            l0(false, i != 0);
            return;
        }
        vbVar.invalidate();
        if (l0(true, i != 0) || i == 0) {
            this.c0.setPivotX(0.0f);
            this.c0.setPivotY(0.0f);
            return;
        }
        this.c0.setPivotX(ul.M(21.0f));
        this.c0.setPivotY(ul.M(12.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.c0, (Property<vb, Float>) View.SCALE_X, i == 1 ? 1.1f : 0.9f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<vb, Float>) View.SCALE_Y, i == 1 ? 1.1f : 0.9f, 1.0f));
        animatorSet.setInterpolator(new OvershootInterpolator());
        animatorSet.setDuration(180L);
        animatorSet.start();
    }

    public final void o0() {
        String str;
        v30 v30Var = this.M;
        if (v30Var != null) {
            v30Var.f();
        }
        if (this.r || (this.n.size() > 0 && ((str = this.w) == null || TextUtils.isEmpty(str)))) {
            this.O.e(true, true);
        } else {
            this.O.e(false, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        tw3 tw3Var = this.e0;
        if (tw3Var == null || !tw3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        tw3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        yt7.f(this.currentAccount).b(this, yt7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        yt7.f(this.currentAccount).n(this, yt7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        tw3 tw3Var = this.e0;
        if (tw3Var != null) {
            tw3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        ce9 ce9Var = this.L;
        if (ce9Var == null) {
            return;
        }
        if (!this.e0.e) {
            ce9Var.setTranslationY(f);
        } else {
            this.fragmentView.setTranslationY(f);
            this.L.setTranslationY(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        v30 v30Var = this.M;
        if (v30Var != null) {
            v30Var.f();
        }
        tw3 tw3Var = this.e0;
        if (tw3Var != null) {
            tw3Var.v();
        }
        t7 t7Var = this.Q;
        if (t7Var != null) {
            t7Var.G(true);
            if (!TextUtils.isEmpty(this.q0)) {
                this.Q.P(this.q0, false);
                this.q0 = null;
                g0(this.Q.getSearchField());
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
        ul.G3(t7Var.getSearchField());
    }
}
