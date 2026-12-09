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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zi4 extends e {
    public int E;
    public int F;
    public ArrayList G;
    public ArrayList H;
    public final LongSparseIntArray I;
    public oi4 J;
    public pi4 K;
    public ui4 L;
    public final ArrayList M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final ArrayList Q;
    public float R;
    public yl5 S;
    public boolean T;
    public c94 U;
    public int V;
    public int W;
    public int X;
    public cv a;
    public wi4 b;
    public aua c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final di7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public zi4(di7 di7Var, ArrayList arrayList) {
        super(null);
        di7 di7Var2;
        this.d = -1;
        this.y = true;
        this.M = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = -5.0f;
        this.r = di7Var;
        if (di7Var == null) {
            di7 di7Var3 = new di7();
            this.r = di7Var3;
            di7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().L0.get(this.r.a);
                di7Var2 = this.r;
                if (obj == null) {
                    break;
                } else {
                    di7Var2.a++;
                }
            }
            di7Var2.b = "";
            di7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(bm.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = dy3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = pa7.C5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        qm.r(this.currentAccount, z);
        di7 di7Var4 = this.r;
        this.E = di7Var4.g;
        this.F = di7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.G = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.H = new ArrayList(this.r.i);
        this.I = this.r.j.clone();
    }

    public static CharSequence E0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            if (!xi7.e1().getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = k10.e(context, R.drawable.msg_other_new_outline);
                    e.setBounds(0, -bm.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - bm.M(8.0f));
                    spannableString.setSpan(new gi4(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = k10.e(context, R.drawable.msg_other_new_filled);
                    Drawable e3 = k10.e(context, R.drawable.msg_other_new_filled_text);
                    int x0 = nwb.x0(null, nwb.Ii, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(x0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(nwb.x0(null, nwb.Hi, false), mode));
                    zo2 zo2Var = new zo2(e2, e3);
                    zo2Var.setBounds(0, 0, zo2Var.getIntrinsicWidth(), zo2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(zo2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static boolean j0(TLRPC.Chat chat) {
        if (we2.y(3, chat)) {
            return true;
        }
        return we2.t0(chat) && !chat.join_request;
    }

    public static boolean n0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            bn[] bnVarArr = (bn[]) spanned.getSpans(0, spanned.length(), bn.class);
            if (bnVarArr != null && bnVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public static void v0(di7 di7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (di7Var.g != i || z4) {
            di7Var.e = -1;
            if (z5) {
                di7Var.d = -1;
            }
        }
        di7Var.g = i;
        di7Var.b = str;
        di7Var.c = arrayList;
        di7Var.m = i2;
        di7Var.i = arrayList3;
        di7Var.h = arrayList2;
        di7Var.n = z;
        if (z2) {
            xi7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.q4;
            ArrayList arrayList4 = messagesController.I0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = dv7.c4;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((di7) messagesController.I0.get(i4)).f);
                }
                di7Var.f = i3 - 1;
                boolean d = ((di7) messagesController.I0.get(0)).d();
                ArrayList arrayList5 = messagesController.I0;
                if (d) {
                    arrayList5.add(1, di7Var);
                } else {
                    arrayList5.add(0, di7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((di7) messagesController.I0.get(i6)).f);
                }
                di7Var.f = i5 + 1;
                messagesController.I0.add(di7Var);
            }
            messagesController.L0.put(di7Var.a, di7Var);
            int i7 = di7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.L4();
            }
            if (hashSet.contains(0)) {
                messagesController.i5(null);
            }
            if (messagesController.I0.size() == 1 && bna.m(messagesController.currentAccount) != 5) {
                bna.m1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", bna.m1).apply();
            }
            messagesController.q3();
        } else {
            eVar.getMessagesController().G3(di7Var);
        }
        ml7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.b(new ox6((Object) messagesStorage, (Object) di7Var, z3, (byte) 6));
        if (z3) {
            TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
            ArrayList T0 = eVar.getMessagesController().T0();
            int size3 = T0.size();
            for (int i8 = 0; i8 < size3; i8 = bh4.g(((di7) T0.get(i8)).a, i8, 1, tL_messages_updateDialogFiltersOrder.order)) {
            }
            eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void x0(TLRPC.TL_error tL_error, e eVar, m41 m41Var) {
        if (tL_error == null || TextUtils.isEmpty(tL_error.text)) {
            return;
        }
        if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
            new fa6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
            kwb.x(null, 2131750606, m41Var, null);
            return;
        }
        if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            kwb.x(null, 2131750605, m41Var, null);
            return;
        }
        if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            new fa6(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
            new fa6(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
            new fa6(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
            kwb.x(null, 2131747879, m41Var, null);
            return;
        }
        if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
            new fa6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        } else if (!"DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
            kwb.x(null, 2131743467, m41Var, null);
        } else {
            new fa6(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        }
    }

    public static void z0(final di7 di7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList<TLRPC.InputPeer> arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        de deVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            de deVar2 = new de(3, null, eVar.getParentActivity());
            deVar2.j0 = false;
            deVar2.show();
            deVar = deVar2;
        }
        TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
        tL_messages_updateDialogFilter.id = di7Var.a;
        tL_messages_updateDialogFilter.flags |= 1;
        TLRPC.TL_dialogFilter tL_dialogFilter = new TLRPC.TL_dialogFilter();
        tL_messages_updateDialogFilter.filter = tL_dialogFilter;
        int i5 = xi7.w5;
        tL_dialogFilter.contacts = (i & 1) != 0;
        tL_dialogFilter.non_contacts = (i & 2) != 0;
        tL_dialogFilter.groups = (i & 4) != 0;
        tL_dialogFilter.broadcasts = (i & 8) != 0;
        tL_dialogFilter.bots = (i & 16) != 0;
        tL_dialogFilter.exclude_muted = (i & 32) != 0;
        tL_dialogFilter.exclude_read = (i & 64) != 0;
        tL_dialogFilter.exclude_archived = (i & 128) != 0;
        tL_dialogFilter.id = di7Var.a;
        tL_dialogFilter.title = new TLRPC.TL_textWithEntities();
        TLRPC.TL_dialogFilter tL_dialogFilter2 = tL_messages_updateDialogFilter.filter;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_dialogFilter2.title;
        tL_textWithEntities.text = str;
        tL_textWithEntities.entities = arrayList;
        tL_dialogFilter2.title_noanimate = z;
        int i6 = tL_dialogFilter2.flags;
        if (i2 < 0) {
            tL_dialogFilter2.flags = i6 & (-134217729);
            tL_dialogFilter2.color = 0;
        } else {
            tL_dialogFilter2.flags = i6 | TLObject.FLAG_27;
            tL_dialogFilter2.color = i2;
        }
        xi7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!gi3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new xh4(longSparseIntArray, (byte) 0));
        }
        int i8 = 0;
        while (i8 < i3) {
            TLRPC.TL_dialogFilter tL_dialogFilter3 = tL_messages_updateDialogFilter.filter;
            if (i8 == 0) {
                arrayList4 = tL_dialogFilter3.include_peers;
                arrayList5 = arrayList2;
            } else if (i8 == 1) {
                arrayList4 = tL_dialogFilter3.exclude_peers;
                arrayList5 = arrayList3;
            } else {
                arrayList4 = tL_dialogFilter3.pinned_peers;
                arrayList5 = arrayList6;
            }
            int size2 = arrayList5.size();
            while (i4 < size2) {
                ArrayList arrayList7 = arrayList5;
                Long l = (Long) arrayList7.get(i4);
                de deVar3 = deVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !gi3.B(longValue)) {
                    if (longValue > 0) {
                        TLRPC.User X1 = messagesController.X1(l);
                        if (X1 != null) {
                            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                            tL_inputPeerUser.user_id = longValue;
                            tL_inputPeerUser.access_hash = X1.access_hash;
                            arrayList4.add(tL_inputPeerUser);
                        }
                    } else {
                        long j = -longValue;
                        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
                        if (M0 != null) {
                            if (we2.T(M0)) {
                                TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                                tL_inputPeerChannel.channel_id = j;
                                tL_inputPeerChannel.access_hash = M0.access_hash;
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
                deVar = deVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final de deVar4 = deVar;
        eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new RequestDelegate() { // from class: yh4
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final de deVar5 = deVar4;
                final di7 di7Var2 = di7Var;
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
                bm.f3(new Runnable() { // from class: ci4
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (!z13) {
                            if (runnable3 != null) {
                                runnable3.run();
                            }
                        } else {
                            de deVar6 = deVar5;
                            if (deVar6 != null) {
                                try {
                                    deVar6.dismiss();
                                } catch (Exception e) {
                                    mf4.g(e, true);
                                }
                            }
                            zi4.v0(di7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
                        }
                    }
                });
            }
        });
        if (z6) {
            return;
        }
        v0(di7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public final void A0(boolean z) {
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.E, z ? this.G : this.H, z);
        usersSelectActivity.G = this.r.c();
        usersSelectActivity.n = new c61((byte) 6, this, z);
        presentFragment(usersSelectActivity);
    }

    public final void B0(qi4 qi4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        de deVar = alertDialog$Builder.a;
        if (z) {
            deVar.S = kh6.M0(2131750665, null);
            if (obj instanceof String) {
                deVar.U = kh6.a0(null, null, 2131750666, charSequence);
            } else if (obj instanceof TLRPC.User) {
                deVar.U = kh6.a0(null, null, 2131750664, charSequence);
            } else {
                deVar.U = kh6.a0(null, null, 2131750667, charSequence);
            }
        } else {
            deVar.S = kh6.M0(2131750670, null);
            if (obj instanceof String) {
                deVar.U = kh6.a0(null, null, 2131750671, charSequence);
            } else if (obj instanceof TLRPC.User) {
                deVar.U = kh6.a0(null, null, 2131750669, charSequence);
            } else {
                deVar.U = kh6.a0(null, null, 2131750672, charSequence);
            }
        }
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.j(kh6.M0(2131744445, null), new vh((Object) this, (Object) qi4Var, z, (byte) 8));
        showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            lxb.X(textView, nwb.q7, null);
        }
    }

    public final void C0() {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.P;
        arrayList3.clear();
        ArrayList arrayList4 = this.Q;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        String M0 = kh6.M0(2131750691, null);
        String M02 = n0(this.x) ? kh6.M0(this.y ? 2131750693 : 2131750692, null) : null;
        final byte b = 0;
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: ei4
            public final /* synthetic */ zi4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                zi4 zi4Var = this.b;
                switch (b2) {
                    case 0:
                        zi4Var.q0();
                        break;
                    case 1:
                        zi4Var.A0(true);
                        break;
                    case 2:
                        zi4Var.e = true;
                        zi4Var.C0();
                        break;
                    case 3:
                        zi4Var.A0(false);
                        break;
                    case 4:
                        zi4Var.f = true;
                        zi4Var.C0();
                        break;
                    default:
                        di7 di7Var = zi4Var.r;
                        if (di7Var != null && di7Var.c()) {
                            zq4.W0(zi4Var, di7Var.a, new zh4(zi4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zi4Var.getParentActivity());
                            String M03 = kh6.M0(2131750748, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M03;
                            deVar.U = kh6.M0(2131750747, null);
                            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                            alertDialog$Builder.j(kh6.M0(2131751556, null), new wh4(zi4Var, (byte) 2));
                            zi4Var.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                lxb.X(textView, nwb.q7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        qi4 qi4Var = new qi4(11, false);
        qi4Var.d = M0;
        qi4Var.e = M02;
        qi4Var.c = onClickListener;
        arrayList4.add(qi4Var);
        this.d = arrayList4.size();
        final byte b2 = 2;
        arrayList4.add(new qi4(2, false));
        arrayList4.add(qi4.d(null));
        String M03 = kh6.M0(2131750731, null);
        qi4 qi4Var2 = new qi4(0, false);
        qi4Var2.d = M03;
        arrayList4.add(qi4Var2);
        qi4 b3 = qi4.b(R.drawable.msg2_chats_add, kh6.M0(2131750771, null), false);
        final byte b4 = 1;
        b3.c = new View.OnClickListener(this) { // from class: ei4
            public final /* synthetic */ zi4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                zi4 zi4Var = this.b;
                switch (b22) {
                    case 0:
                        zi4Var.q0();
                        break;
                    case 1:
                        zi4Var.A0(true);
                        break;
                    case 2:
                        zi4Var.e = true;
                        zi4Var.C0();
                        break;
                    case 3:
                        zi4Var.A0(false);
                        break;
                    case 4:
                        zi4Var.f = true;
                        zi4Var.C0();
                        break;
                    default:
                        di7 di7Var = zi4Var.r;
                        if (di7Var != null && di7Var.c()) {
                            zq4.W0(zi4Var, di7Var.a, new zh4(zi4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zi4Var.getParentActivity());
                            String M032 = kh6.M0(2131750748, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M032;
                            deVar.U = kh6.M0(2131750747, null);
                            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                            alertDialog$Builder.j(kh6.M0(2131751556, null), new wh4(zi4Var, (byte) 2));
                            zi4Var.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                lxb.X(textView, nwb.q7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        arrayList4.add(b3);
        int i2 = this.E;
        int i3 = xi7.w5;
        if ((i2 & 1) != 0) {
            arrayList4.add(qi4.c(1, kh6.M0(2131750749, null), "contacts", true));
        }
        if ((this.E & 2) != 0) {
            arrayList4.add(qi4.c(2, kh6.M0(2131750676, null), "non_contacts", true));
        }
        final byte b5 = 4;
        if ((this.E & 4) != 0) {
            arrayList4.add(qi4.c(4, kh6.M0(2131750732, null), "groups", true));
        }
        if ((this.E & 8) != 0) {
            arrayList4.add(qi4.c(8, kh6.M0(2131750758, null), "channels", true));
        }
        if ((this.E & 16) != 0) {
            arrayList4.add(qi4.c(16, kh6.M0(2131750759, null), "bots", true));
        }
        int i4 = 5;
        if (this.G.isEmpty()) {
            i = 5;
        } else {
            int size = (this.e || this.G.size() < 8) ? this.G.size() : Math.min(5, this.G.size());
            int i5 = 0;
            while (true) {
                arrayList2 = this.G;
                if (i5 >= size) {
                    break;
                }
                int i6 = i4;
                long longValue = ((Long) arrayList2.get(i5)).longValue();
                qi4 qi4Var3 = new qi4(1, false);
                qi4Var3.g = true;
                qi4Var3.h = longValue;
                arrayList4.add(qi4Var3);
                i5++;
                i4 = i6;
            }
            i = i4;
            if (size != arrayList2.size()) {
                qi4 b6 = qi4.b(R.drawable.arrow_more, kh6.G(this.G.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b6.c = new View.OnClickListener(this) { // from class: ei4
                    public final /* synthetic */ zi4 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        zi4 zi4Var = this.b;
                        switch (b22) {
                            case 0:
                                zi4Var.q0();
                                break;
                            case 1:
                                zi4Var.A0(true);
                                break;
                            case 2:
                                zi4Var.e = true;
                                zi4Var.C0();
                                break;
                            case 3:
                                zi4Var.A0(false);
                                break;
                            case 4:
                                zi4Var.f = true;
                                zi4Var.C0();
                                break;
                            default:
                                di7 di7Var = zi4Var.r;
                                if (di7Var != null && di7Var.c()) {
                                    zq4.W0(zi4Var, di7Var.a, new zh4(zi4Var, (byte) 0));
                                    break;
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zi4Var.getParentActivity());
                                    String M032 = kh6.M0(2131750748, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M032;
                                    deVar.U = kh6.M0(2131750747, null);
                                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                    alertDialog$Builder.j(kh6.M0(2131751556, null), new wh4(zi4Var, (byte) 2));
                                    zi4Var.showDialog(deVar);
                                    TextView textView = (TextView) deVar.d(-1);
                                    if (textView != null) {
                                        lxb.X(textView, nwb.q7, null);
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
        arrayList4.add(qi4.d(kh6.M0(2131750730, null)));
        di7 di7Var = this.r;
        if (!di7Var.c()) {
            String M04 = kh6.M0(2131750736, null);
            qi4 qi4Var4 = new qi4(0, false);
            qi4Var4.d = M04;
            arrayList4.add(qi4Var4);
            qi4 b7 = qi4.b(R.drawable.msg2_chats_add, kh6.M0(2131750673, null), false);
            final byte b8 = 3;
            b7.c = new View.OnClickListener(this) { // from class: ei4
                public final /* synthetic */ zi4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b8;
                    zi4 zi4Var = this.b;
                    switch (b22) {
                        case 0:
                            zi4Var.q0();
                            break;
                        case 1:
                            zi4Var.A0(true);
                            break;
                        case 2:
                            zi4Var.e = true;
                            zi4Var.C0();
                            break;
                        case 3:
                            zi4Var.A0(false);
                            break;
                        case 4:
                            zi4Var.f = true;
                            zi4Var.C0();
                            break;
                        default:
                            di7 di7Var2 = zi4Var.r;
                            if (di7Var2 != null && di7Var2.c()) {
                                zq4.W0(zi4Var, di7Var2.a, new zh4(zi4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zi4Var.getParentActivity());
                                String M032 = kh6.M0(2131750748, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M032;
                                deVar.U = kh6.M0(2131750747, null);
                                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                alertDialog$Builder.j(kh6.M0(2131751556, null), new wh4(zi4Var, (byte) 2));
                                zi4Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    lxb.X(textView, nwb.q7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b7);
            int i7 = this.E;
            int i8 = xi7.w5;
            if ((i7 & 32) != 0) {
                arrayList4.add(qi4.c(32, kh6.M0(2131750694, null), "muted", false));
            }
            if ((this.E & 64) != 0) {
                arrayList4.add(qi4.c(64, kh6.M0(2131750675, null), "read", false));
            }
            if ((this.E & 128) != 0) {
                arrayList4.add(qi4.c(128, kh6.M0(2131750762, null), "archived", false));
            }
            if (!this.H.isEmpty()) {
                int size2 = (this.f || this.H.size() < 8) ? this.H.size() : Math.min(i, this.H.size());
                int i9 = 0;
                while (true) {
                    arrayList = this.H;
                    if (i9 >= size2) {
                        break;
                    }
                    long longValue2 = ((Long) arrayList.get(i9)).longValue();
                    qi4 qi4Var5 = new qi4(1, false);
                    qi4Var5.g = false;
                    qi4Var5.h = longValue2;
                    arrayList4.add(qi4Var5);
                    i9++;
                }
                if (size2 != arrayList.size()) {
                    qi4 b9 = qi4.b(R.drawable.arrow_more, kh6.G(this.H.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b9.c = new View.OnClickListener(this) { // from class: ei4
                        public final /* synthetic */ zi4 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b22 = b5;
                            zi4 zi4Var = this.b;
                            switch (b22) {
                                case 0:
                                    zi4Var.q0();
                                    break;
                                case 1:
                                    zi4Var.A0(true);
                                    break;
                                case 2:
                                    zi4Var.e = true;
                                    zi4Var.C0();
                                    break;
                                case 3:
                                    zi4Var.A0(false);
                                    break;
                                case 4:
                                    zi4Var.f = true;
                                    zi4Var.C0();
                                    break;
                                default:
                                    di7 di7Var2 = zi4Var.r;
                                    if (di7Var2 != null && di7Var2.c()) {
                                        zq4.W0(zi4Var, di7Var2.a, new zh4(zi4Var, (byte) 0));
                                        break;
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zi4Var.getParentActivity());
                                        String M032 = kh6.M0(2131750748, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M032;
                                        deVar.U = kh6.M0(2131750747, null);
                                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                        alertDialog$Builder.j(kh6.M0(2131751556, null), new wh4(zi4Var, (byte) 2));
                                        zi4Var.showDialog(deVar);
                                        TextView textView = (TextView) deVar.d(-1);
                                        if (textView != null) {
                                            lxb.X(textView, nwb.q7, null);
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
            arrayList4.add(qi4.d(kh6.M0(2131750735, null)));
        }
        if (getMessagesController().o4 || !getUserConfig().p()) {
            arrayList4.add(new qi4(9, false));
            arrayList4.add(new qi4(10, false));
            arrayList4.add(qi4.d(kh6.M0(2131750574, null)));
        }
        ArrayList arrayList5 = this.M;
        if (arrayList5.isEmpty()) {
            String M05 = kh6.M0(2131750661, null);
            qi4 qi4Var6 = new qi4(0, false);
            qi4Var6.d = M05;
            qi4Var6.f = true;
            arrayList4.add(qi4Var6);
            arrayList4.add(qi4.b(R.drawable.msg2_link2, kh6.M0(2131750660, null), false));
            arrayList4.add(qi4.d(kh6.M0(2131750701, null)));
        } else {
            String M06 = kh6.M0(2131750703, null);
            qi4 qi4Var7 = new qi4(0, false);
            qi4Var7.d = M06;
            qi4Var7.f = true;
            arrayList4.add(qi4Var7);
            arrayList4.add(new qi4(8, false));
            for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = (TL_chatlists.TL_exportedChatlistInvite) arrayList5.get(i10);
                qi4 qi4Var8 = new qi4(7, false);
                qi4Var8.m = tL_exportedChatlistInvite;
                arrayList4.add(qi4Var8);
            }
            arrayList4.add(qi4.d(di7Var.c() ? kh6.M0(2131750701, null) : kh6.M0(2131750702, null)));
        }
        if (!this.s) {
            qi4 b10 = qi4.b(0, kh6.M0(2131750748, null), true);
            final byte b11 = 5;
            b10.c = new View.OnClickListener(this) { // from class: ei4
                public final /* synthetic */ zi4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b11;
                    zi4 zi4Var = this.b;
                    switch (b22) {
                        case 0:
                            zi4Var.q0();
                            break;
                        case 1:
                            zi4Var.A0(true);
                            break;
                        case 2:
                            zi4Var.e = true;
                            zi4Var.C0();
                            break;
                        case 3:
                            zi4Var.A0(false);
                            break;
                        case 4:
                            zi4Var.f = true;
                            zi4Var.C0();
                            break;
                        default:
                            di7 di7Var2 = zi4Var.r;
                            if (di7Var2 != null && di7Var2.c()) {
                                zq4.W0(zi4Var, di7Var2.a, new zh4(zi4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zi4Var.getParentActivity());
                                String M032 = kh6.M0(2131750748, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M032;
                                deVar.U = kh6.M0(2131750747, null);
                                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                alertDialog$Builder.j(kh6.M0(2131751556, null), new wh4(zi4Var, (byte) 2));
                                zi4Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    lxb.X(textView, nwb.q7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b10);
            arrayList4.add(qi4.d(null));
        }
        wi4 wi4Var = this.b;
        if (wi4Var != null) {
            wi4Var.E(arrayList3, arrayList4);
        }
    }

    public final void D0() {
        int hiddenChildCount;
        View X;
        try {
            if (this.a != null) {
                int x0 = nwb.x0(null, nwb.y6, false);
                int x02 = nwb.x0(null, nwb.Xl, false);
                if (x0 == this.W && x02 == this.X) {
                    return;
                }
                this.W = x0;
                this.X = x02;
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        cv cvVar = this.a;
                        hiddenChildCount = i == 1 ? cvVar.getHiddenChildCount() : i == 2 ? cvVar.getCachedChildCount() : cvVar.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            X = this.a.getChildAt(i2);
                        } else {
                            cv cvVar2 = this.a;
                            X = i == 1 ? cvVar2.X(i2) : i == 2 ? cvVar2.Q(i2) : cvVar2.P(i2);
                        }
                        if (X instanceof kjc) {
                            kjc kjcVar = (kjc) X;
                            kjcVar.b0 = true;
                            kjcVar.R = x0;
                            kjcVar.S = x02;
                            if (i != 0) {
                                ((kjc) X).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.m6));
        hashSet.add(Integer.valueOf(nwb.ji));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return k0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.s;
        xta xtaVar = this.simpleActionBar;
        di7 di7Var = this.r;
        byte b2 = 0;
        if (z) {
            xtaVar.setTitle(kh6.M0(2131750686, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = xtaVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(pa7.C5(dy3.m(di7Var.b, titleFontMetricsInt, false, null, 0), di7Var.c, titleFontMetricsInt, false));
            xta xtaVar2 = this.simpleActionBar;
            if (xtaVar2 != null) {
                if (xtaVar2.getTitleTextView() != null) {
                    this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
                }
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new op2(this, (byte) 16));
        this.c = this.simpleActionBar.C(1, kh6.M0(this.s ? 2131751711 : 2131745610, null), null, null);
        ha1 ha1Var = new ha1((byte) 2, context, this);
        this.fragmentView = ha1Var;
        cv cvVar = new cv((byte) 17, context, (Object) this);
        this.a = cvVar;
        cvVar.y1();
        this.a.setLayoutManager(new ra6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        ha1Var.addView(this.a, k1f.c(-1.0f, -1));
        cv cvVar2 = this.a;
        wi4 wi4Var = new wi4(this, context);
        this.b = wi4Var;
        cvVar2.setAdapter(wi4Var);
        this.a.setOnItemClickListener(new u(this, (byte) 27));
        this.a.setOnItemLongClickListener(new wh4(this, b));
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63.h);
        je3Var.n(350L);
        this.a.setItemAnimator(je3Var);
        this.a.setOnScrollListener(new qq2(this, (byte) 11));
        l0(false);
        if (!this.O && di7Var != null && di7Var.c()) {
            this.O = true;
            TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = di7Var.a;
            this.N = getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new bi4(this, b2));
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        cc2 cc2Var = new cc2(this, (byte) 4);
        arrayList.add(new nxb(this.a, 16, new Class[]{zk5.class, gtb.class, kjc.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
        arrayList.add(new nxb(this.a, 262144, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.p7));
        arrayList.add(new nxb(this.a, 262144, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.q6));
        arrayList.add(new nxb(this.a, 262144, new Class[]{gtb.class}, new String[]{"ImageView"}, (Drawable[]) null, (mxb) null, nwb.N6));
        arrayList.add(new nxb(this.a, 0, new Class[]{kjc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, cc2Var, nwb.n6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean k0(boolean z) {
        if (!this.c.x.f) {
            return true;
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z2 = this.s;
            de deVar = alertDialog$Builder.a;
            if (z2) {
                deVar.S = kh6.M0(2131750741, null);
                deVar.U = kh6.M0(2131750743, null);
                alertDialog$Builder.j(kh6.M0(2131750742, null), new wh4(this, b));
            } else {
                deVar.S = kh6.M0(2131750740, null);
                deVar.U = kh6.M0(2131750744, null);
                alertDialog$Builder.j(kh6.M0(2131754201, null), new wh4(this, (byte) 3));
            }
            alertDialog$Builder.g(kh6.M0(2131747246, null), new wh4(this, (byte) 4));
            showDialog(deVar);
        }
        return false;
    }

    public final void l0(boolean z) {
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(this.x) && this.x.length() <= 12;
        if (z3) {
            z3 = ((this.E & xi7.x5) == 0 && this.G.isEmpty()) ? false : true;
            if (z3 && !this.s) {
                this.h = false;
                di7 di7Var = this.r;
                if (di7Var.h.size() != this.G.size()) {
                    this.h = true;
                }
                if (di7Var.i.size() != this.H.size()) {
                    this.h = true;
                }
                if (di7Var.m != this.F) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(di7Var.h);
                    Collections.sort(this.G);
                    if (!di7Var.h.equals(this.G)) {
                        this.h = true;
                    }
                    Collections.sort(di7Var.i);
                    Collections.sort(this.H);
                    if (!di7Var.i.equals(this.H)) {
                        this.h = true;
                    }
                }
                if (di7Var.n == (!this.y) && TextUtils.equals(di7Var.b, this.x) && di7Var.g == this.E) {
                    z2 = this.h;
                }
                z3 = z2;
            }
        }
        this.c.a(z3, z);
    }

    public final void m0() {
        String M0;
        if (this.s) {
            if (TextUtils.isEmpty(this.x) || !this.n) {
                int i = this.E;
                int i2 = xi7.x5;
                int i3 = i & i2;
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = kh6.M0(2131750688, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = kh6.M0(2131750689, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = kh6.M0(2131750749, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = kh6.M0(2131750676, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = kh6.M0(2131750732, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = kh6.M0(2131750759, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = kh6.M0(2131750758, null);
                    }
                    M0 = "";
                }
                String str = M0.length() <= 12 ? M0 : "";
                this.x = str;
                oi4 oi4Var = this.J;
                if (oi4Var != null) {
                    oi4Var.e(bn.cloneSpans(str, -1, oi4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                ig9 L = this.a.L(this.d);
                if (L != null) {
                    this.b.y(L);
                }
            }
        }
    }

    public final void o0() {
        xi7 messagesController = getMessagesController();
        di7 di7Var = this.r;
        messagesController.z5(di7Var);
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        for (int i = 0; i < di7Var.h.size(); i++) {
            long longValue = ((Long) di7Var.h.get(i)).longValue();
            if (longValue < 0 && j0(getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().j1(longValue));
            }
        }
        if (arrayList.size() > (getUserConfig().p() ? getMessagesController().n4.n1 : getMessagesController().n4.m1).f()) {
            showDialog(new fa6(4, this.currentAccount, null, getParentActivity(), this));
            return;
        }
        if (arrayList.isEmpty()) {
            vh4 vh4Var = new vh4(di7Var, null);
            vh4Var.y = new zh4(this, (byte) 3);
            vh4Var.x = new zh4(this, (byte) 4);
            presentFragment(vh4Var);
            return;
        }
        TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = di7Var.a;
        tL_chatlists_exportChatlistInvite.peers = arrayList;
        tL_chatlists_exportChatlistInvite.title = "";
        getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new bi4(this, (byte) 1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        xv3 xv3Var;
        ui4 ui4Var = this.L;
        if (ui4Var == null || (xv3Var = ui4Var.b) == null || !xv3Var.e) {
            return k0(z);
        }
        if (!z) {
            return false;
        }
        xv3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        C0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.N != 0) {
            getConnectionsManager().cancelRequest(this.N, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        ui4 ui4Var;
        View view = this.fragmentView;
        if (view == null || (ui4Var = this.L) == null || !ui4Var.b.e) {
            return;
        }
        view.requestLayout();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        C0();
        c94 c94Var = this.U;
        if (c94Var != null) {
            c94Var.run();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        xv3 xv3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            D0();
            try {
                ui4 ui4Var = this.L;
                if (ui4Var != null && (xv3Var = ui4Var.b) != null && xv3Var.getEditText() != null && (themedColor = getThemedColor(nwb.Di)) != this.V) {
                    this.V = themedColor;
                    this.L.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    public final void p0() {
        if (!this.w) {
            finishFragment();
            return;
        }
        this.w = false;
        Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
        di7 di7Var = this.r;
        Spannable C5 = pa7.C5(dy3.m(di7Var.b, titleFontMetricsInt, false, null, 0), di7Var.c, titleFontMetricsInt, false);
        xta xtaVar = this.simpleActionBar;
        xtaVar.getClass();
        t63 t63Var = t63.h;
        if (xtaVar.N()) {
            xtaVar.c.e(C5, true, 220L, t63Var);
        } else {
            xtaVar.setTitle(C5);
        }
    }

    public final void q0() {
        this.y = !this.y;
        pi4 pi4Var = this.K;
        if (pi4Var != null) {
            mj mjVar = pi4Var.r;
            String str = null;
            if (n0(this.x)) {
                str = kh6.M0(this.y ? 2131750693 : 2131750692, null);
            }
            mjVar.setText(str);
        }
        qm.r(this.currentAccount, this.y);
        l0(true);
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null) {
            if (xtaVar.getTitleTextView() != null) {
                this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
            }
        }
    }

    public final void r0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite != null) {
            int i = 0;
            while (true) {
                arrayList = this.M;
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
                    di7 di7Var = this.r;
                    int i2 = di7Var.g;
                    int i3 = xi7.w5;
                    di7Var.g = i2 & (-513);
                }
                C0();
            }
        }
    }

    public final void s0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite == null) {
            return;
        }
        int i = 0;
        while (true) {
            arrayList = this.M;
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
        C0();
    }

    public final void t0(int i, boolean z) {
        di7 di7Var;
        if (this.T || (di7Var = this.r) == null || !di7Var.c() || !di7Var.e()) {
            return;
        }
        this.T = true;
        this.U = new c94((Object) this, z, i, (byte) 1);
        if (getLayoutContainer() != null) {
            this.U.run();
            this.U = null;
        }
    }

    public final void u0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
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
                t0(size, false);
            }
        } else if (size > 0 && size > i) {
            t0(size, true);
        } else if (i > 0) {
            t0(i, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0() {
        yl5 yl5Var = this.S;
        if (yl5Var != null) {
            yl5Var.f(true);
            this.S = null;
        }
        y0(new ai4(this, (byte) 0), true);
    }

    public final void y0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        z0(this.r, this.E, charSequenceArr[0].toString(), getMediaDataController().Y(charSequenceArr, false, true), true ^ this.y, this.F, this.G, this.H, this.I, this.s, false, this.h, true, z, this, new i04(this, runnable, (byte) 29));
    }
}
