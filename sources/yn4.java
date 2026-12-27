// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yn4 extends e {
    public int H;
    public int I;
    public ArrayList J;
    public ArrayList K;
    public final LongSparseIntArray L;
    public on4 M;
    public pn4 N;
    public tn4 O;
    public final ArrayList P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final ArrayList T;
    public float U;
    public ls5 V;
    public boolean W;
    public td4 X;
    public int Y;
    public int Z;
    public cw a;
    public int a0;
    public vn4 b;
    public r3b c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final cp7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public yn4(cp7 cp7Var, ArrayList arrayList) {
        super(null);
        cp7 cp7Var2;
        this.d = -1;
        this.y = true;
        this.P = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = -5.0f;
        this.r = cp7Var;
        if (cp7Var == null) {
            cp7 cp7Var3 = new cp7();
            this.r = cp7Var3;
            cp7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().O0.get(this.r.a);
                cp7Var2 = this.r;
                if (obj == null) {
                    break;
                } else {
                    cp7Var2.a++;
                }
            }
            cp7Var2.b = "";
            cp7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(an.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = o24.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = hh7.O5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        pn.r(this.currentAccount, z);
        cp7 cp7Var4 = this.r;
        this.H = cp7Var4.g;
        this.I = cp7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.J = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.K = new ArrayList(this.r.i);
        this.L = this.r.j.clone();
    }

    public static void D0(cp7 cp7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (cp7Var.g != i || z4) {
            cp7Var.e = -1;
            if (z5) {
                cp7Var.d = -1;
            }
        }
        cp7Var.g = i;
        cp7Var.b = str;
        cp7Var.c = arrayList;
        cp7Var.m = i2;
        cp7Var.i = arrayList3;
        cp7Var.h = arrayList2;
        cp7Var.n = z;
        if (z2) {
            wp7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.u4;
            ArrayList arrayList4 = messagesController.L0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = q28.c4;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((cp7) messagesController.L0.get(i4)).f);
                }
                cp7Var.f = i3 - 1;
                boolean d = ((cp7) messagesController.L0.get(0)).d();
                ArrayList arrayList5 = messagesController.L0;
                if (d) {
                    arrayList5.add(1, cp7Var);
                } else {
                    arrayList5.add(0, cp7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((cp7) messagesController.L0.get(i6)).f);
                }
                cp7Var.f = i5 + 1;
                messagesController.L0.add(cp7Var);
            }
            messagesController.O0.put(cp7Var.a, cp7Var);
            int i7 = cp7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.R4();
            }
            if (hashSet.contains(0)) {
                messagesController.o5(null);
            }
            if (messagesController.L0.size() == 1 && pwa.m(messagesController.currentAccount) != 5) {
                pwa.n1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", pwa.n1).apply();
            }
            messagesController.v3();
        } else {
            eVar.getMessagesController().M3(cp7Var);
        }
        ms7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.b(new k47((Object) messagesStorage, (Object) cp7Var, z3, (byte) 6));
        if (z3) {
            yad yadVar = new yad();
            ArrayList V0 = eVar.getMessagesController().V0();
            int size3 = V0.size();
            for (int i8 = 0; i8 < size3; i8 = cz6.f(((cp7) V0.get(i8)).a, i8, 1, yadVar.order)) {
            }
            eVar.getConnectionsManager().sendRequest(yadVar, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void F0(TLRPC.TL_error tL_error, e eVar, w51 w51Var) {
        if (tL_error == null || TextUtils.isEmpty(tL_error.text)) {
            return;
        }
        if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
            new ih6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
            uwb.v(null, 2131750571, w51Var, null);
            return;
        }
        if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            uwb.v(null, 2131750570, w51Var, null);
            return;
        }
        if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            new ih6(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
            new ih6(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
            new ih6(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
            uwb.v(null, 2131747778, w51Var, null);
            return;
        }
        if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
            new ih6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        } else if (!"DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
            uwb.v(null, 2131743328, w51Var, null);
        } else {
            new ih6(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        }
    }

    public static void H0(final cp7 cp7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList<TLRPC.InputPeer> arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        df dfVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            df dfVar2 = new df(3, null, eVar.getParentActivity());
            dfVar2.m0 = false;
            dfVar2.show();
            dfVar = dfVar2;
        }
        xad xadVar = new xad();
        xadVar.id = cp7Var.a;
        TLRPC.TL_dialogFilter tL_dialogFilter = new TLRPC.TL_dialogFilter();
        xadVar.filter = tL_dialogFilter;
        int i5 = wp7.A5;
        tL_dialogFilter.contacts = (i & 1) != 0;
        tL_dialogFilter.non_contacts = (i & 2) != 0;
        tL_dialogFilter.groups = (i & 4) != 0;
        tL_dialogFilter.broadcasts = (i & 8) != 0;
        tL_dialogFilter.bots = (i & 16) != 0;
        tL_dialogFilter.exclude_muted = (i & 32) != 0;
        tL_dialogFilter.exclude_read = (i & 64) != 0;
        tL_dialogFilter.exclude_archived = (i & 128) != 0;
        tL_dialogFilter.id = cp7Var.a;
        tL_dialogFilter.title = new TLRPC.TL_textWithEntities();
        TLRPC.DialogFilter dialogFilter = xadVar.filter;
        TLRPC.TL_textWithEntities tL_textWithEntities = dialogFilter.title;
        tL_textWithEntities.text = str;
        tL_textWithEntities.entities = arrayList;
        dialogFilter.title_noanimate = z;
        int i6 = dialogFilter.flags;
        if (i2 < 0) {
            dialogFilter.flags = i6 & (-134217729);
            dialogFilter.color = 0;
        } else {
            dialogFilter.flags = i6 | TLObject.FLAG_27;
            dialogFilter.color = i2;
        }
        wp7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!cm3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new xm4(longSparseIntArray, (byte) 0));
        }
        int i8 = 0;
        while (i8 < i3) {
            TLRPC.DialogFilter dialogFilter2 = xadVar.filter;
            if (i8 == 0) {
                arrayList4 = dialogFilter2.include_peers;
                arrayList5 = arrayList2;
            } else if (i8 == 1) {
                arrayList4 = dialogFilter2.exclude_peers;
                arrayList5 = arrayList3;
            } else {
                arrayList4 = dialogFilter2.pinned_peers;
                arrayList5 = arrayList6;
            }
            int size2 = arrayList5.size();
            while (i4 < size2) {
                ArrayList arrayList7 = arrayList5;
                Long l = (Long) arrayList7.get(i4);
                df dfVar3 = dfVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !cm3.B(longValue)) {
                    if (longValue > 0) {
                        TLRPC.User b2 = messagesController.b2(l);
                        if (b2 != null) {
                            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                            tL_inputPeerUser.user_id = longValue;
                            tL_inputPeerUser.access_hash = b2.access_hash;
                            arrayList4.add(tL_inputPeerUser);
                        }
                    } else {
                        long j = -longValue;
                        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
                        if (O0 != null) {
                            if (xg2.T(O0)) {
                                TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                                tL_inputPeerChannel.channel_id = j;
                                tL_inputPeerChannel.access_hash = O0.access_hash;
                                arrayList4.add(tL_inputPeerChannel);
                            } else {
                                TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                                tL_inputPeerChat.chat_id = j;
                                arrayList4.add(tL_inputPeerChat);
                            }
                        }
                    }
                }
                i4++;
                dfVar = dfVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final df dfVar4 = dfVar;
        eVar.getConnectionsManager().sendRequest(xadVar, new RequestDelegate() { // from class: ym4
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final df dfVar5 = dfVar4;
                final cp7 cp7Var2 = cp7Var;
                final int i10 = i;
                final String str2 = str;
                final ArrayList arrayList8 = arrayList;
                final boolean z8 = z;
                final int i11 = i2;
                final ArrayList arrayList9 = arrayList2;
                final ArrayList arrayList10 = arrayList3;
                final boolean z9 = z2;
                final boolean z10 = z3;
                final boolean z11 = z4;
                final boolean z12 = z5;
                final e eVar2 = eVar;
                final Runnable runnable2 = runnable;
                an.h3(new Runnable() { // from class: cn4
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (!z13) {
                            if (runnable3 != null) {
                                runnable3.run();
                            }
                        } else {
                            df dfVar6 = dfVar5;
                            if (dfVar6 != null) {
                                try {
                                    dfVar6.dismiss();
                                } catch (Exception e) {
                                    lk4.g(e, true);
                                }
                            }
                            yn4.D0(cp7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
                        }
                    }
                });
            }
        });
        if (z6) {
            return;
        }
        D0(cp7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public static CharSequence M0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            if (!wp7.g1().getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = w50.e(context, R.drawable.msg_other_new_outline);
                    e.setBounds(0, -an.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - an.M(8.0f));
                    spannableString.setSpan(new gn4(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = w50.e(context, R.drawable.msg_other_new_filled);
                    Drawable e3 = w50.e(context, R.drawable.msg_other_new_filled_text);
                    int v0 = fqd.v0(null, fqd.Ci, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(v0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(fqd.v0(null, fqd.Bi, false), mode));
                    jr2 jr2Var = new jr2(e2, e3);
                    jr2Var.setBounds(0, 0, jr2Var.getIntrinsicWidth(), jr2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(jr2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static boolean r0(TLRPC.Chat chat) {
        if (xg2.y(3, chat)) {
            return true;
        }
        return xg2.t0(chat) && !chat.join_request;
    }

    public static boolean v0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            ao[] aoVarArr = (ao[]) spanned.getSpans(0, spanned.length(), ao.class);
            if (aoVarArr != null && aoVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public final void A0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite == null) {
            return;
        }
        int i = 0;
        while (true) {
            arrayList = this.P;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (TextUtils.equals(((TL_chatlists.TL_exportedChatlistInvite) arrayList.get(i)).url, tL_exportedChatlistInvite.url)) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            arrayList.add(tL_exportedChatlistInvite);
        } else {
            arrayList.set(i, tL_exportedChatlistInvite);
        }
        K0();
    }

    public final void B0(int i, boolean z) {
        cp7 cp7Var;
        if (this.W || (cp7Var = this.r) == null || !cp7Var.c() || !cp7Var.e()) {
            return;
        }
        this.W = true;
        this.X = new td4((Object) this, z, i, (byte) 1);
        if (getLayoutContainer() != null) {
            this.X.run();
            this.X = null;
        }
    }

    public final void C0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        int size;
        int i;
        if (arrayList != null) {
            i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!arrayList2.contains(arrayList.get(i2))) {
                    i++;
                }
            }
            size = 0;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                if (!arrayList.contains(arrayList2.get(i3))) {
                    size++;
                }
            }
        } else {
            size = arrayList2.size();
            i = 0;
        }
        if (!z) {
            if (size > 0) {
                B0(size, false);
            }
        } else if (size > 0 && size > i) {
            B0(size, true);
        } else if (i > 0) {
            B0(i, false);
        }
    }

    public final void E0() {
        ls5 ls5Var = this.V;
        if (ls5Var != null) {
            ls5Var.f(true);
            this.V = null;
        }
        G0(new an4(this, (byte) 0), true);
    }

    public final void G0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        H0(this.r, this.H, charSequenceArr[0].toString(), getMediaDataController().Z(charSequenceArr, false, true), !this.y, this.I, this.J, this.K, this.L, this.s, false, this.h, true, z, this, new dn4(this, runnable, (byte) 1));
    }

    public final void I0(boolean z) {
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.H, z ? this.J : this.K, z);
        usersSelectActivity.J = this.r.c();
        usersSelectActivity.n = new m71((byte) 6, this, z);
        presentFragment(usersSelectActivity);
    }

    public final void J0(qn4 qn4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        df dfVar = alertDialog$Builder.a;
        if (z) {
            dfVar.V = oo6.M0(2131750630, null);
            if (obj instanceof String) {
                dfVar.X = oo6.a0(null, null, 2131750631, charSequence);
            } else if (obj instanceof TLRPC.User) {
                dfVar.X = oo6.a0(null, null, 2131750629, charSequence);
            } else {
                dfVar.X = oo6.a0(null, null, 2131750632, charSequence);
            }
        } else {
            dfVar.V = oo6.M0(2131750635, null);
            if (obj instanceof String) {
                dfVar.X = oo6.a0(null, null, 2131750636, charSequence);
            } else if (obj instanceof TLRPC.User) {
                dfVar.X = oo6.a0(null, null, 2131750634, charSequence);
            } else {
                dfVar.X = oo6.a0(null, null, 2131750637, charSequence);
            }
        }
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        alertDialog$Builder.j(oo6.M0(2131744308, null), new vi((Object) this, (Object) qn4Var, z, (byte) 8));
        showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            hrd.X(textView, fqd.k7, null);
        }
    }

    public final void K0() {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.S;
        arrayList3.clear();
        ArrayList arrayList4 = this.T;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        String M0 = oo6.M0(2131750656, null);
        String M02 = v0(this.x) ? oo6.M0(this.y ? 2131750658 : 2131750657, null) : null;
        final byte b = 0;
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: en4
            public final /* synthetic */ yn4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                yn4 yn4Var = this.b;
                switch (b2) {
                    case 0:
                        yn4Var.y0();
                        break;
                    case 1:
                        yn4Var.I0(true);
                        break;
                    case 2:
                        yn4Var.e = true;
                        yn4Var.K0();
                        break;
                    case 3:
                        yn4Var.I0(false);
                        break;
                    case 4:
                        yn4Var.f = true;
                        yn4Var.K0();
                        break;
                    default:
                        cp7 cp7Var = yn4Var.r;
                        if (cp7Var != null && cp7Var.c()) {
                            gw4.X0(yn4Var, cp7Var.a, new zm4(yn4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yn4Var.getParentActivity());
                            String M03 = oo6.M0(2131750713, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M03;
                            dfVar.X = oo6.M0(2131750712, null);
                            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                            alertDialog$Builder.j(oo6.M0(2131751521, null), new wm4(yn4Var, (byte) 2));
                            yn4Var.showDialog(dfVar);
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                hrd.X(textView, fqd.k7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        qn4 qn4Var = new qn4(11, false);
        qn4Var.d = M0;
        qn4Var.e = M02;
        qn4Var.c = onClickListener;
        arrayList4.add(qn4Var);
        this.d = arrayList4.size();
        final byte b2 = 2;
        arrayList4.add(new qn4(2, false));
        arrayList4.add(qn4.d(null));
        String M03 = oo6.M0(2131750696, null);
        qn4 qn4Var2 = new qn4(0, false);
        qn4Var2.d = M03;
        arrayList4.add(qn4Var2);
        qn4 b3 = qn4.b(R.drawable.msg2_chats_add, oo6.M0(2131750736, null), false);
        final byte b4 = 1;
        b3.c = new View.OnClickListener(this) { // from class: en4
            public final /* synthetic */ yn4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                yn4 yn4Var = this.b;
                switch (b22) {
                    case 0:
                        yn4Var.y0();
                        break;
                    case 1:
                        yn4Var.I0(true);
                        break;
                    case 2:
                        yn4Var.e = true;
                        yn4Var.K0();
                        break;
                    case 3:
                        yn4Var.I0(false);
                        break;
                    case 4:
                        yn4Var.f = true;
                        yn4Var.K0();
                        break;
                    default:
                        cp7 cp7Var = yn4Var.r;
                        if (cp7Var != null && cp7Var.c()) {
                            gw4.X0(yn4Var, cp7Var.a, new zm4(yn4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yn4Var.getParentActivity());
                            String M032 = oo6.M0(2131750713, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M032;
                            dfVar.X = oo6.M0(2131750712, null);
                            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                            alertDialog$Builder.j(oo6.M0(2131751521, null), new wm4(yn4Var, (byte) 2));
                            yn4Var.showDialog(dfVar);
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                hrd.X(textView, fqd.k7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        arrayList4.add(b3);
        int i2 = this.H;
        int i3 = wp7.A5;
        if ((i2 & 1) != 0) {
            arrayList4.add(qn4.c(1, oo6.M0(2131750714, null), "contacts", true));
        }
        if ((this.H & 2) != 0) {
            arrayList4.add(qn4.c(2, oo6.M0(2131750641, null), "non_contacts", true));
        }
        final byte b5 = 4;
        if ((this.H & 4) != 0) {
            arrayList4.add(qn4.c(4, oo6.M0(2131750697, null), "groups", true));
        }
        if ((this.H & 8) != 0) {
            arrayList4.add(qn4.c(8, oo6.M0(2131750723, null), "channels", true));
        }
        if ((this.H & 16) != 0) {
            arrayList4.add(qn4.c(16, oo6.M0(2131750724, null), "bots", true));
        }
        int i4 = 5;
        if (this.J.isEmpty()) {
            i = 5;
        } else {
            int size = (this.e || this.J.size() < 8) ? this.J.size() : Math.min(5, this.J.size());
            int i5 = 0;
            while (true) {
                arrayList2 = this.J;
                if (i5 >= size) {
                    break;
                }
                int i6 = i4;
                long longValue = ((Long) arrayList2.get(i5)).longValue();
                qn4 qn4Var3 = new qn4(1, false);
                qn4Var3.g = true;
                qn4Var3.h = longValue;
                arrayList4.add(qn4Var3);
                i5++;
                i4 = i6;
            }
            i = i4;
            if (size != arrayList2.size()) {
                qn4 b6 = qn4.b(R.drawable.arrow_more, oo6.G(this.J.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b6.c = new View.OnClickListener(this) { // from class: en4
                    public final /* synthetic */ yn4 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        yn4 yn4Var = this.b;
                        switch (b22) {
                            case 0:
                                yn4Var.y0();
                                break;
                            case 1:
                                yn4Var.I0(true);
                                break;
                            case 2:
                                yn4Var.e = true;
                                yn4Var.K0();
                                break;
                            case 3:
                                yn4Var.I0(false);
                                break;
                            case 4:
                                yn4Var.f = true;
                                yn4Var.K0();
                                break;
                            default:
                                cp7 cp7Var = yn4Var.r;
                                if (cp7Var != null && cp7Var.c()) {
                                    gw4.X0(yn4Var, cp7Var.a, new zm4(yn4Var, (byte) 0));
                                    break;
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yn4Var.getParentActivity());
                                    String M032 = oo6.M0(2131750713, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M032;
                                    dfVar.X = oo6.M0(2131750712, null);
                                    alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(oo6.M0(2131751521, null), new wm4(yn4Var, (byte) 2));
                                    yn4Var.showDialog(dfVar);
                                    TextView textView = (TextView) dfVar.d(-1);
                                    if (textView != null) {
                                        hrd.X(textView, fqd.k7, null);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                };
                arrayList4.add(b6);
            }
        }
        arrayList4.add(qn4.d(oo6.M0(2131750695, null)));
        cp7 cp7Var = this.r;
        if (!cp7Var.c()) {
            String M04 = oo6.M0(2131750701, null);
            qn4 qn4Var4 = new qn4(0, false);
            qn4Var4.d = M04;
            arrayList4.add(qn4Var4);
            qn4 b7 = qn4.b(R.drawable.msg2_chats_add, oo6.M0(2131750638, null), false);
            final byte b8 = 3;
            b7.c = new View.OnClickListener(this) { // from class: en4
                public final /* synthetic */ yn4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b8;
                    yn4 yn4Var = this.b;
                    switch (b22) {
                        case 0:
                            yn4Var.y0();
                            break;
                        case 1:
                            yn4Var.I0(true);
                            break;
                        case 2:
                            yn4Var.e = true;
                            yn4Var.K0();
                            break;
                        case 3:
                            yn4Var.I0(false);
                            break;
                        case 4:
                            yn4Var.f = true;
                            yn4Var.K0();
                            break;
                        default:
                            cp7 cp7Var2 = yn4Var.r;
                            if (cp7Var2 != null && cp7Var2.c()) {
                                gw4.X0(yn4Var, cp7Var2.a, new zm4(yn4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yn4Var.getParentActivity());
                                String M032 = oo6.M0(2131750713, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = M032;
                                dfVar.X = oo6.M0(2131750712, null);
                                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                alertDialog$Builder.j(oo6.M0(2131751521, null), new wm4(yn4Var, (byte) 2));
                                yn4Var.showDialog(dfVar);
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    hrd.X(textView, fqd.k7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b7);
            int i7 = this.H;
            int i8 = wp7.A5;
            if ((i7 & 32) != 0) {
                arrayList4.add(qn4.c(32, oo6.M0(2131750659, null), "muted", false));
            }
            if ((this.H & 64) != 0) {
                arrayList4.add(qn4.c(64, oo6.M0(2131750640, null), "read", false));
            }
            if ((this.H & 128) != 0) {
                arrayList4.add(qn4.c(128, oo6.M0(2131750727, null), "archived", false));
            }
            if (!this.K.isEmpty()) {
                int size2 = (this.f || this.K.size() < 8) ? this.K.size() : Math.min(i, this.K.size());
                int i9 = 0;
                while (true) {
                    arrayList = this.K;
                    if (i9 >= size2) {
                        break;
                    }
                    long longValue2 = ((Long) arrayList.get(i9)).longValue();
                    qn4 qn4Var5 = new qn4(1, false);
                    qn4Var5.g = false;
                    qn4Var5.h = longValue2;
                    arrayList4.add(qn4Var5);
                    i9++;
                }
                if (size2 != arrayList.size()) {
                    qn4 b9 = qn4.b(R.drawable.arrow_more, oo6.G(this.K.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b9.c = new View.OnClickListener(this) { // from class: en4
                        public final /* synthetic */ yn4 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b22 = b5;
                            yn4 yn4Var = this.b;
                            switch (b22) {
                                case 0:
                                    yn4Var.y0();
                                    break;
                                case 1:
                                    yn4Var.I0(true);
                                    break;
                                case 2:
                                    yn4Var.e = true;
                                    yn4Var.K0();
                                    break;
                                case 3:
                                    yn4Var.I0(false);
                                    break;
                                case 4:
                                    yn4Var.f = true;
                                    yn4Var.K0();
                                    break;
                                default:
                                    cp7 cp7Var2 = yn4Var.r;
                                    if (cp7Var2 != null && cp7Var2.c()) {
                                        gw4.X0(yn4Var, cp7Var2.a, new zm4(yn4Var, (byte) 0));
                                        break;
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yn4Var.getParentActivity());
                                        String M032 = oo6.M0(2131750713, null);
                                        df dfVar = alertDialog$Builder.a;
                                        dfVar.V = M032;
                                        dfVar.X = oo6.M0(2131750712, null);
                                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                        alertDialog$Builder.j(oo6.M0(2131751521, null), new wm4(yn4Var, (byte) 2));
                                        yn4Var.showDialog(dfVar);
                                        TextView textView = (TextView) dfVar.d(-1);
                                        if (textView != null) {
                                            hrd.X(textView, fqd.k7, null);
                                            break;
                                        }
                                    }
                                    break;
                            }
                        }
                    };
                    arrayList4.add(b9);
                }
            }
            arrayList4.add(qn4.d(oo6.M0(2131750700, null)));
        }
        if (getMessagesController().s4 || !getUserConfig().p()) {
            arrayList4.add(new qn4(9, false));
            arrayList4.add(new qn4(10, false));
            arrayList4.add(qn4.d(oo6.M0(2131750539, null)));
        }
        ArrayList arrayList5 = this.P;
        if (arrayList5.isEmpty()) {
            String M05 = oo6.M0(2131750626, null);
            qn4 qn4Var6 = new qn4(0, false);
            qn4Var6.d = M05;
            qn4Var6.f = true;
            arrayList4.add(qn4Var6);
            arrayList4.add(qn4.b(R.drawable.msg2_link2, oo6.M0(2131750625, null), false));
            arrayList4.add(qn4.d(oo6.M0(2131750666, null)));
        } else {
            String M06 = oo6.M0(2131750668, null);
            qn4 qn4Var7 = new qn4(0, false);
            qn4Var7.d = M06;
            qn4Var7.f = true;
            arrayList4.add(qn4Var7);
            arrayList4.add(new qn4(8, false));
            for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = (TL_chatlists.TL_exportedChatlistInvite) arrayList5.get(i10);
                qn4 qn4Var8 = new qn4(7, false);
                qn4Var8.m = tL_exportedChatlistInvite;
                arrayList4.add(qn4Var8);
            }
            arrayList4.add(qn4.d(cp7Var.c() ? oo6.M0(2131750666, null) : oo6.M0(2131750667, null)));
        }
        if (!this.s) {
            qn4 b10 = qn4.b(0, oo6.M0(2131750713, null), true);
            final byte b11 = 5;
            b10.c = new View.OnClickListener(this) { // from class: en4
                public final /* synthetic */ yn4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b11;
                    yn4 yn4Var = this.b;
                    switch (b22) {
                        case 0:
                            yn4Var.y0();
                            break;
                        case 1:
                            yn4Var.I0(true);
                            break;
                        case 2:
                            yn4Var.e = true;
                            yn4Var.K0();
                            break;
                        case 3:
                            yn4Var.I0(false);
                            break;
                        case 4:
                            yn4Var.f = true;
                            yn4Var.K0();
                            break;
                        default:
                            cp7 cp7Var2 = yn4Var.r;
                            if (cp7Var2 != null && cp7Var2.c()) {
                                gw4.X0(yn4Var, cp7Var2.a, new zm4(yn4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yn4Var.getParentActivity());
                                String M032 = oo6.M0(2131750713, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = M032;
                                dfVar.X = oo6.M0(2131750712, null);
                                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                alertDialog$Builder.j(oo6.M0(2131751521, null), new wm4(yn4Var, (byte) 2));
                                yn4Var.showDialog(dfVar);
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    hrd.X(textView, fqd.k7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b10);
            arrayList4.add(qn4.d(null));
        }
        vn4 vn4Var = this.b;
        if (vn4Var != null) {
            vn4Var.E(arrayList3, arrayList4);
        }
    }

    public final void L0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.a != null) {
                int v0 = fqd.v0(null, fqd.s6, false);
                int v02 = fqd.v0(null, fqd.Rl, false);
                if (v0 == this.Z && v02 == this.a0) {
                    return;
                }
                this.Z = v0;
                this.a0 = v02;
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        cw cwVar = this.a;
                        hiddenChildCount = i == 1 ? cwVar.getHiddenChildCount() : i == 2 ? cwVar.getCachedChildCount() : cwVar.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.a.getChildAt(i2);
                        } else {
                            cw cwVar2 = this.a;
                            Z = i == 1 ? cwVar2.Z(i2) : i == 2 ? cwVar2.S(i2) : cwVar2.R(i2);
                        }
                        if (Z instanceof xde) {
                            xde xdeVar = (xde) Z;
                            xdeVar.e0 = true;
                            xdeVar.U = v0;
                            xdeVar.V = v02;
                            if (i != 0) {
                                ((xde) Z).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.s6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.g6));
        hashSet.add(Integer.valueOf(fqd.di));
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return s0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.s;
        o3b o3bVar = this.simpleActionBar;
        cp7 cp7Var = this.r;
        byte b2 = 0;
        if (z) {
            o3bVar.setTitle(oo6.M0(2131750651, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = o3bVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(hh7.O5(o24.m(cp7Var.b, titleFontMetricsInt, false, null, 0), cp7Var.c, titleFontMetricsInt, false));
            o3b o3bVar2 = this.simpleActionBar;
            if (o3bVar2 != null) {
                if (o3bVar2.getTitleTextView() != null) {
                    this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
                }
            }
        }
        byte b3 = 17;
        this.simpleActionBar.setActionBarMenuOnItemClick(new rk2(this, b3));
        this.c = this.simpleActionBar.D(1, oo6.M0(this.s ? 2131751676 : 2131745508, null), null, null);
        tb1 tb1Var = new tb1((byte) 2, context, this);
        this.fragmentView = tb1Var;
        cw cwVar = new cw(b3, context, this);
        this.a = cwVar;
        cwVar.z1();
        this.a.setLayoutManager(new vh6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        tb1Var.addView(this.a, hyg.c(-1.0f, -1));
        cw cwVar2 = this.a;
        vn4 vn4Var = new vn4(this, context);
        this.b = vn4Var;
        cwVar2.setAdapter(vn4Var);
        this.a.setOnItemClickListener(new t(this, (byte) 28));
        this.a.setOnItemLongClickListener(new wm4(this, b));
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93.h);
        kh3Var.n(350L);
        this.a.setItemAnimator(kh3Var);
        this.a.setOnScrollListener(new ss2(this, (byte) 12));
        t0(false);
        if (!this.R && cp7Var != null && cp7Var.c()) {
            this.R = true;
            zyc zycVar = new zyc();
            t2c t2cVar = new t2c();
            zycVar.chatlist = t2cVar;
            t2cVar.filter_id = cp7Var.a;
            this.Q = getConnectionsManager().sendRequest(zycVar, new bn4(this, b2));
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ae2 ae2Var = new ae2(this, (byte) 4);
        arrayList.add(new jrd(this.a, 16, new Class[]{mr5.class, ymd.class, xde.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
        arrayList.add(new jrd(this.a, 262144, new Class[]{ymd.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, fqd.j7));
        arrayList.add(new jrd(this.a, 262144, new Class[]{ymd.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, fqd.k6));
        arrayList.add(new jrd(this.a, 262144, new Class[]{ymd.class}, new String[]{"ImageView"}, (Drawable[]) null, (ird) null, fqd.H6));
        arrayList.add(new jrd(this.a, 0, new Class[]{xde.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ae2Var, fqd.h6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        a04 a04Var;
        tn4 tn4Var = this.O;
        if (tn4Var == null || (a04Var = tn4Var.b) == null || !a04Var.e) {
            return s0(z);
        }
        if (!z) {
            return false;
        }
        a04Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        K0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Q != 0) {
            getConnectionsManager().cancelRequest(this.Q, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        tn4 tn4Var;
        View view = this.fragmentView;
        if (view == null || (tn4Var = this.O) == null || !tn4Var.b.e) {
            return;
        }
        view.requestLayout();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        K0();
        td4 td4Var = this.X;
        if (td4Var != null) {
            td4Var.run();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        a04 a04Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            L0();
            try {
                tn4 tn4Var = this.O;
                if (tn4Var != null && (a04Var = tn4Var.b) != null && a04Var.getEditText() != null && (themedColor = getThemedColor(fqd.xi)) != this.Y) {
                    this.Y = themedColor;
                    this.O.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }

    public final boolean s0(boolean z) {
        if (!this.c.x.f) {
            return true;
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z2 = this.s;
            df dfVar = alertDialog$Builder.a;
            if (z2) {
                dfVar.V = oo6.M0(2131750706, null);
                dfVar.X = oo6.M0(2131750708, null);
                alertDialog$Builder.j(oo6.M0(2131750707, null), new wm4(this, b));
            } else {
                dfVar.V = oo6.M0(2131750705, null);
                dfVar.X = oo6.M0(2131750709, null);
                alertDialog$Builder.j(oo6.M0(2131754169, null), new wm4(this, (byte) 3));
            }
            alertDialog$Builder.g(oo6.M0(2131747145, null), new wm4(this, (byte) 4));
            showDialog(dfVar);
        }
        return false;
    }

    public final void t0(boolean z) {
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(this.x) && this.x.length() <= 12;
        if (z3) {
            z3 = ((this.H & wp7.B5) == 0 && this.J.isEmpty()) ? false : true;
            if (z3 && !this.s) {
                this.h = false;
                cp7 cp7Var = this.r;
                if (cp7Var.h.size() != this.J.size()) {
                    this.h = true;
                }
                if (cp7Var.i.size() != this.K.size()) {
                    this.h = true;
                }
                if (cp7Var.m != this.I) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(cp7Var.h);
                    Collections.sort(this.J);
                    if (!cp7Var.h.equals(this.J)) {
                        this.h = true;
                    }
                    Collections.sort(cp7Var.i);
                    Collections.sort(this.K);
                    if (!cp7Var.i.equals(this.K)) {
                        this.h = true;
                    }
                }
                if (cp7Var.n == (!this.y) && TextUtils.equals(cp7Var.b, this.x) && cp7Var.g == this.H) {
                    z2 = this.h;
                }
                z3 = z2;
            }
        }
        this.c.a(z3, z);
    }

    public final void u0() {
        String M0;
        if (this.s) {
            if (TextUtils.isEmpty(this.x) || !this.n) {
                int i = this.H;
                int i2 = wp7.B5;
                int i3 = i & i2;
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = oo6.M0(2131750653, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = oo6.M0(2131750654, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = oo6.M0(2131750714, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = oo6.M0(2131750641, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = oo6.M0(2131750697, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = oo6.M0(2131750724, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = oo6.M0(2131750723, null);
                    }
                    M0 = "";
                }
                String str = M0.length() <= 12 ? M0 : "";
                this.x = str;
                on4 on4Var = this.M;
                if (on4Var != null) {
                    on4Var.e(ao.cloneSpans(str, -1, on4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                qo9 N = this.a.N(this.d);
                if (N != null) {
                    this.b.y(N);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0() {
        wp7 messagesController = getMessagesController();
        cp7 cp7Var = this.r;
        messagesController.F5(cp7Var);
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        for (int i = 0; i < cp7Var.h.size(); i++) {
            long longValue = ((Long) cp7Var.h.get(i)).longValue();
            if (longValue < 0 && r0(getMessagesController().O0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().n1(longValue));
            }
        }
        if (arrayList.size() > (getUserConfig().p() ? getMessagesController().r4.s1 : getMessagesController().r4.r1).f()) {
            showDialog(new ih6(4, this.currentAccount, null, getParentActivity(), this));
            return;
        }
        if (arrayList.isEmpty()) {
            vm4 vm4Var = new vm4(cp7Var, null);
            vm4Var.y = new zm4(this, (byte) 3);
            vm4Var.x = new zm4(this, (byte) 4);
            presentFragment(vm4Var);
            return;
        }
        xyc xycVar = new xyc();
        t2c t2cVar = new t2c();
        xycVar.chatlist = t2cVar;
        t2cVar.filter_id = cp7Var.a;
        xycVar.peers = arrayList;
        xycVar.title = "";
        getConnectionsManager().sendRequest(xycVar, new bn4(this, (byte) 1));
    }

    public final void x0() {
        if (!this.w) {
            finishFragment();
            return;
        }
        this.w = false;
        Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
        cp7 cp7Var = this.r;
        Spannable O5 = hh7.O5(o24.m(cp7Var.b, titleFontMetricsInt, false, null, 0), cp7Var.c, titleFontMetricsInt, false);
        o3b o3bVar = this.simpleActionBar;
        o3bVar.getClass();
        c93 c93Var = c93.h;
        if (o3bVar.N()) {
            o3bVar.c.f(O5, true, 220L, c93Var);
        } else {
            o3bVar.setTitle(O5);
        }
    }

    public final void y0() {
        this.y = !this.y;
        pn4 pn4Var = this.N;
        if (pn4Var != null) {
            mk mkVar = pn4Var.r;
            String str = null;
            if (v0(this.x)) {
                str = oo6.M0(this.y ? 2131750658 : 2131750657, null);
            }
            mkVar.setText(str);
        }
        pn.r(this.currentAccount, this.y);
        t0(true);
        o3b o3bVar = this.simpleActionBar;
        if (o3bVar != null) {
            if (o3bVar.getTitleTextView() != null) {
                this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
            }
        }
    }

    public final void z0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite != null) {
            int i = 0;
            while (true) {
                arrayList = this.P;
                if (i >= arrayList.size()) {
                    i = -1;
                    break;
                } else if (TextUtils.equals(((TL_chatlists.TL_exportedChatlistInvite) arrayList.get(i)).url, tL_exportedChatlistInvite.url)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i >= 0) {
                arrayList.remove(i);
                if (arrayList.isEmpty()) {
                    cp7 cp7Var = this.r;
                    int i2 = cp7Var.g;
                    int i3 = wp7.A5;
                    cp7Var.g = i2 & (-513);
                }
                K0();
            }
        }
    }
}
