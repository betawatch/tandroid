// default package

import android.graphics.RectF;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w0(int i, t87 t87Var) {
        this.a = (byte) 17;
        this.b = i;
        this.c = t87Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        byte b = this.a;
        byte b2 = 2;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((qic) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((m) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((ii2) view).c(z, true);
                break;
            case 3:
                ((bw1) obj).l8(i2);
                break;
            case 4:
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                w22 w22Var = ((ChatAttachAlertPhotoLayout) obj).d;
                w22Var.g2.getActionBarMenuOnItemClick().b(i2);
                w22Var.h2.v(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                j54 j54Var = (j54) obj;
                if (j54Var.n != null && i2 != j54Var.s) {
                    cec cecVar = j54Var.r;
                    if (cecVar != null) {
                        cecVar.A = i2;
                    }
                    j54Var.b(i2, true);
                    j54Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((ub4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                ((ac5) obj).h1.x(i2, true);
                break;
            case 9:
                ac5 ac5Var = (ac5) ((bf5) obj).d;
                ac5Var.z0(i2);
                ac5Var.dismiss();
                break;
            case 10:
                fn6 fn6Var = (fn6) obj;
                if (!fn6Var.c.q() && !fn6Var.c.I) {
                    int n0 = fn6Var.n0(i2);
                    if (fn6Var.c.getCurrentPosition() == n0) {
                        Object c0 = fn6Var.c0();
                        if (c0 instanceof en6) {
                            ((en6) c0).v();
                            break;
                        }
                    } else {
                        fn6Var.u0(n0, true);
                        fn6Var.c.D(n0);
                        break;
                    }
                }
                break;
            case 11:
                ((dq6) obj).S.f1(i2 + 8);
                break;
            case 12:
                kgb kgbVar = (kgb) obj;
                boolean contains = kgbVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = kgbVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    kgbVar.e.remove(Integer.valueOf(i2));
                }
                ol.e0(kgbVar.b, new lm7(kgbVar, r7));
                break;
            case 13:
                ((xq7) obj).W0(i2);
                break;
            case 14:
                wz7 wz7Var = (wz7) obj;
                if (wz7Var.e.getAdapter() instanceof l34) {
                    r44 r44Var = ((l34) wz7Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !r44Var.x1) {
                        if (i2 == 0 && r44Var.w1) {
                            r44Var.P(true, true, false);
                            break;
                        }
                    } else {
                        r44Var.P(true, false, i2 == 1);
                        break;
                    }
                }
                wz7Var.e.x(i2, false);
                break;
            case 15:
                wc8 wc8Var = (wc8) obj;
                m8 m8Var = wc8Var.L;
                if (m8Var != null && m8Var.isShowing()) {
                    wc8Var.L.d(true);
                }
                if (i2 == 0) {
                    qj.J(wc8Var.getParentActivity(), wc8Var.I.a(), new sc8(wc8Var, (byte) 4));
                    break;
                } else {
                    wc8Var.a0(wc8Var.b, wc8Var.c, true, 0);
                    wc8Var.finishFragment();
                    break;
                }
                break;
            case 16:
                ke8 ke8Var = (ke8) obj;
                m8 m8Var2 = ke8Var.n0;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    ke8Var.n0.d(true);
                }
                if (i2 == 0) {
                    qj.J(ke8Var.getParentActivity(), ke8Var.V.a(), new de8(ke8Var, b2));
                    break;
                } else {
                    ke8Var.j0(0, true);
                    break;
                }
                break;
            case 17:
                t87 t87Var = (t87) obj;
                int i3 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    ol.d3(new ub7((Object) dda.B(i2), t87.B0(t87Var.k), t87Var.e1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 18:
                ((ht8) obj).b.x(i2, true);
                break;
            case 19:
                kqc kqcVar = (kqc) obj;
                if (kqcVar.V == null && view.getAlpha() != 0.0f) {
                    kqcVar.c(i2, true);
                    break;
                }
                break;
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                byte b3 = 14;
                if (i2 == 0) {
                    qw8 qw8Var = profileActivity.O;
                    if (!qw8Var.F1) {
                        if (uoa.t0(qw8Var.getClosestTab())) {
                            qw8 qw8Var2 = profileActivity.O;
                            profileActivity.O.U0(qw8Var2.s1(qw8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().j5()) {
                            profileActivity.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                            ohb D = ohb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new pw8(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new dq8((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (uoa.t0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    qw8 qw8Var3 = profileActivity.O;
                    int s1 = qw8Var3.s1(qw8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(s1, a);
                    h71 h71Var = profileActivity.D5;
                    if (h71Var != null) {
                        h71Var.run();
                        profileActivity.D5 = null;
                    }
                    t31.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<t87> actionModeSelected = profileActivity.O.getActionModeSelected();
                    if (actionModeSelected != null) {
                        for (int i4 = 0; i4 < actionModeSelected.size(); i4++) {
                            TL_stories.StoryItem storyItem = actionModeSelected.valueAt(i4).l;
                            if (storyItem != null) {
                                arrayList2.add(storyItem);
                            }
                        }
                    }
                    profileActivity.O.E(false);
                    if (!arrayList2.isEmpty()) {
                        ub7 ub7Var = new ub7((Object) profileActivity, a, s1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(s1, a, arrayList2);
                        b41.b0(profileActivity).K(R.raw.chats_archived, ol.T2(pf6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), pf6.M0(2131743526, null), ub7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    h71 h71Var2 = profileActivity.D5;
                    if (h71Var2 != null) {
                        h71Var2.run();
                        profileActivity.D5 = null;
                    }
                    t31.e();
                    boolean z3 = profileActivity.O.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<t87> actionModeSelected2 = profileActivity.O.getActionModeSelected();
                    if (actionModeSelected2 != null) {
                        int i5 = 0;
                        for (int i6 = 0; i6 < actionModeSelected2.size(); i6++) {
                            TL_stories.StoryItem storyItem2 = actionModeSelected2.valueAt(i6).l;
                            if (storyItem2 != null) {
                                arrayList3.add(storyItem2);
                                i5++;
                            }
                        }
                        i = i5;
                    } else {
                        i = 0;
                    }
                    profileActivity.O.E(false);
                    if (z3) {
                        profileActivity.O.f1(8);
                    }
                    if (!arrayList3.isEmpty()) {
                        boolean[] zArr2 = new boolean[arrayList3.size()];
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList3.get(i7);
                            zArr2[i7] = storyItem3.pinned;
                            storyItem3.pinned = z3;
                        }
                        profileActivity.getMessagesController().O1().q0(e, arrayList3, false);
                        boolean[] zArr3 = {false};
                        boolean z4 = z3;
                        profileActivity.D5 = new h71((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        he7 he7Var = new he7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? b41.b0(profileActivity).L(R.raw.contact_check, pf6.G(i, "StorySavedTitle", new Object[0]), pf6.M0(2131744124, null), pf6.M0(2131743526, null), he7Var).j() : b41.b0(profileActivity).J(R.raw.chats_archived, pf6.G(i, "StoryArchived", new Object[0]), pf6.M0(2131743526, null), 5000, false, he7Var).j()).w = new ns8(profileActivity, zArr3, b3);
                        break;
                    }
                }
                break;
            case 21:
                a59 a59Var = ((l49) obj).h;
                m95 m95Var = a59Var.d;
                ArrayList arrayList4 = a59Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    a59Var.w = true;
                    a59Var.h.a(i2, true);
                    int i8 = ((j49) arrayList4.get(i2)).d;
                    int K0 = m95Var.K0();
                    if ((m95Var.m(i8) != null || Math.abs(i8 - K0) <= a59Var.r * 9) && mka.c()) {
                        d49 d49Var = new d49(a59Var.getContext());
                        d49Var.a = ((j49) arrayList4.get(i2)).d;
                        m95Var.v0(d49Var);
                        break;
                    } else {
                        a59Var.c.G0();
                        e07 e07Var = a59Var.f;
                        e07Var.b = K0 < i8 ? (byte) 0 : (byte) 1;
                        e07Var.o(i8, 0, false, false);
                        break;
                    }
                }
                break;
            case 22:
                ej ejVar = (ej) obj;
                EditTextBoldCursor editTextBoldCursor = ejVar.i1;
                ol.u1(editTextBoldCursor);
                ejVar.j1.a(Integer.valueOf(i2), editTextBoldCursor.getText().toString());
                ejVar.dismiss();
                break;
            case 23:
                ((hm9) obj).Q.f4(i2);
                break;
            case 24:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.p0;
                scrollSlidingTextTabStrip.g(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 25:
                xwa xwaVar = ((ywa) obj).a2;
                int i10 = xwa.w;
                xwaVar.a(i2);
                break;
            case 26:
                ((xwa) obj).a(i2);
                break;
            case 27:
                p7b p7bVar = (p7b) obj;
                p7bVar.i0.D(i2);
                p7bVar.p0(i2, true);
                break;
            case 28:
                kgc kgcVar = (kgc) obj;
                int i11 = kgcVar.b.i.q;
                if (i11 == 2) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    mi0.e().b(false);
                    kgcVar.updateAppUpdateViews(i2, true);
                    break;
                } else if (i11 == 3) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    mi0 e2 = mi0.e();
                    if (e2.j) {
                        HttpGetFileTask httpGetFileTask = e2.l;
                        if (httpGetFileTask != null) {
                            httpGetFileTask.cancel(false);
                        }
                        e2.j = false;
                        es7.e().k(es7.T4, new Object[0]);
                    }
                    kgcVar.updateAppUpdateViews(i2, true);
                    break;
                } else {
                    File g = a.a.g();
                    if (g != null) {
                        ol.t2(g, "Telegram.apk", "application/vnd.android.package-archive", kgcVar.d, null, false);
                        break;
                    }
                }
                break;
            default:
                l1d l1dVar = (l1d) obj;
                EditText editText = l1dVar.a;
                TextView[] textViewArr = l1dVar.O;
                TextView textView = textViewArr[i2];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i2].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    l1dVar.a();
                    l1dVar.a();
                    Runnable runnable = l1dVar.r;
                    if (runnable != null) {
                        editText.post(runnable);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
