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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w0(int i, u87 u87Var) {
        this.a = (byte) 17;
        this.b = i;
        this.c = u87Var;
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
                ((ji2) view).c(z, true);
                break;
            case 3:
                ((cw1) obj).l8(i2);
                break;
            case 4:
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                x22 x22Var = ((ChatAttachAlertPhotoLayout) obj).d;
                x22Var.g2.getActionBarMenuOnItemClick().b(i2);
                x22Var.h2.v(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                k54 k54Var = (k54) obj;
                if (k54Var.n != null && i2 != k54Var.s) {
                    cec cecVar = k54Var.r;
                    if (cecVar != null) {
                        cecVar.A = i2;
                    }
                    k54Var.b(i2, true);
                    k54Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((ub4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                ((bc5) obj).h1.x(i2, true);
                break;
            case 9:
                bc5 bc5Var = (bc5) ((cf5) obj).d;
                bc5Var.z0(i2);
                bc5Var.dismiss();
                break;
            case 10:
                gn6 gn6Var = (gn6) obj;
                if (!gn6Var.c.q() && !gn6Var.c.I) {
                    int n0 = gn6Var.n0(i2);
                    if (gn6Var.c.getCurrentPosition() == n0) {
                        Object c0 = gn6Var.c0();
                        if (c0 instanceof fn6) {
                            ((fn6) c0).v();
                            break;
                        }
                    } else {
                        gn6Var.u0(n0, true);
                        gn6Var.c.D(n0);
                        break;
                    }
                }
                break;
            case 11:
                ((eq6) obj).S.j1(i2 + 8);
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
                pl.e0(kgbVar.b, new lm7(kgbVar, r7));
                break;
            case 13:
                ((xq7) obj).W0(i2);
                break;
            case 14:
                wz7 wz7Var = (wz7) obj;
                if (wz7Var.e.getAdapter() instanceof m34) {
                    s44 s44Var = ((m34) wz7Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !s44Var.x1) {
                        if (i2 == 0 && s44Var.w1) {
                            s44Var.P(true, true, false);
                            break;
                        }
                    } else {
                        s44Var.P(true, false, i2 == 1);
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
                    rj.J(wc8Var.getParentActivity(), wc8Var.I.a(), new sc8(wc8Var, (byte) 4));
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
                    rj.J(ke8Var.getParentActivity(), ke8Var.V.a(), new de8(ke8Var, b2));
                    break;
                } else {
                    ke8Var.j0(0, true);
                    break;
                }
                break;
            case 17:
                u87 u87Var = (u87) obj;
                int i3 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    pl.e3(new ub7((Object) dda.B(i2), u87.B0(u87Var.k), u87Var.f1(), (Object) keyboardButtonProto.getData(), (byte) 17));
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
                RectF rectF = ProfileActivity.a7;
                byte b3 = 14;
                if (i2 == 0) {
                    qw8 qw8Var = profileActivity.O;
                    if (!qw8Var.F1) {
                        if (uoa.x0(qw8Var.getClosestTab())) {
                            qw8 qw8Var2 = profileActivity.O;
                            profileActivity.O.Y0(qw8Var2.x1(qw8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().l5()) {
                            profileActivity.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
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
                if (uoa.x0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    qw8 qw8Var3 = profileActivity.O;
                    int x1 = qw8Var3.x1(qw8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(x1, a);
                    i71 i71Var = profileActivity.D5;
                    if (i71Var != null) {
                        i71Var.run();
                        profileActivity.D5 = null;
                    }
                    u31.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<u87> actionModeSelected = profileActivity.O.getActionModeSelected();
                    if (actionModeSelected != null) {
                        for (int i4 = 0; i4 < actionModeSelected.size(); i4++) {
                            TL_stories.StoryItem storyItem = actionModeSelected.valueAt(i4).l;
                            if (storyItem != null) {
                                arrayList2.add(storyItem);
                            }
                        }
                    }
                    profileActivity.O.F(false);
                    if (!arrayList2.isEmpty()) {
                        ub7 ub7Var = new ub7((Object) profileActivity, a, x1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(x1, a, arrayList2);
                        c41.b0(profileActivity).K(R.raw.chats_archived, pl.U2(qf6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), qf6.M0(2131743524, null), ub7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    i71 i71Var2 = profileActivity.D5;
                    if (i71Var2 != null) {
                        i71Var2.run();
                        profileActivity.D5 = null;
                    }
                    u31.e();
                    boolean z3 = profileActivity.O.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<u87> actionModeSelected2 = profileActivity.O.getActionModeSelected();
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
                    profileActivity.O.F(false);
                    if (z3) {
                        profileActivity.O.j1(8);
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
                        profileActivity.D5 = new i71((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        ce7 ce7Var = new ce7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? c41.b0(profileActivity).L(R.raw.contact_check, qf6.G(i, "StorySavedTitle", new Object[0]), qf6.M0(2131744122, null), qf6.M0(2131743524, null), ce7Var).j() : c41.b0(profileActivity).J(R.raw.chats_archived, qf6.G(i, "StoryArchived", new Object[0]), qf6.M0(2131743524, null), 5000, false, ce7Var).j()).w = new ns8(profileActivity, zArr3, b3);
                        break;
                    }
                }
                break;
            case 21:
                a59 a59Var = ((l49) obj).h;
                n95 n95Var = a59Var.d;
                ArrayList arrayList4 = a59Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    a59Var.w = true;
                    a59Var.h.a(i2, true);
                    int i8 = ((j49) arrayList4.get(i2)).d;
                    int K0 = n95Var.K0();
                    if ((n95Var.m(i8) != null || Math.abs(i8 - K0) <= a59Var.r * 9) && mka.c()) {
                        d49 d49Var = new d49(a59Var.getContext());
                        d49Var.a = ((j49) arrayList4.get(i2)).d;
                        n95Var.v0(d49Var);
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
                fj fjVar = (fj) obj;
                EditTextBoldCursor editTextBoldCursor = fjVar.i1;
                pl.v1(editTextBoldCursor);
                fjVar.j1.a(Integer.valueOf(i2), editTextBoldCursor.getText().toString());
                fjVar.dismiss();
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
                    ni0.e().b(false);
                    kgcVar.updateAppUpdateViews(i2, true);
                    break;
                } else if (i11 == 3) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    ni0 e2 = ni0.e();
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
                        pl.u2(g, "Telegram.apk", "application/vnd.android.package-archive", kgcVar.d, null, false);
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
