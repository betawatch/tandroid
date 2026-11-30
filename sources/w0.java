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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w0(int i, a77 a77Var) {
        this.a = (byte) 16;
        this.b = i;
        this.c = a77Var;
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
                ((ngc) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((m) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((ch2) view).c(z, true);
                break;
            case 3:
                ((cv1) obj).k8(i2);
                break;
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.x1;
                chatAttachAlertPhotoLayout.b.U2.getActionBarMenuOnItemClick().b(i2);
                chatAttachAlertPhotoLayout.x.U(null, null);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                s34 s34Var = (s34) obj;
                if (s34Var.n != null && i2 != s34Var.s) {
                    acc accVar = s34Var.r;
                    if (accVar != null) {
                        accVar.A = i2;
                    }
                    s34Var.b(i2, true);
                    s34Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((ea4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                ((ia5) obj).l1.x(i2, true);
                break;
            case 9:
                ia5 ia5Var = (ia5) ((id5) obj).d;
                ia5Var.F0(i2);
                ia5Var.dismiss();
                break;
            case 10:
                ol6 ol6Var = (ol6) obj;
                if (!ol6Var.c.s() && !ol6Var.c.I) {
                    int m0 = ol6Var.m0(i2);
                    if (ol6Var.c.getCurrentPosition() == m0) {
                        Object b0 = ol6Var.b0();
                        if (b0 instanceof nl6) {
                            ((nl6) b0).u();
                            break;
                        }
                    } else {
                        ol6Var.t0(m0, true);
                        ol6Var.c.F(m0);
                        break;
                    }
                }
                break;
            case 11:
                ((lo6) obj).S.f1(i2 + 8);
                break;
            case 12:
                meb mebVar = (meb) obj;
                boolean contains = mebVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = mebVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    mebVar.e.remove(Integer.valueOf(i2));
                }
                hl.e0(mebVar.b, new uk7(mebVar, r8));
                break;
            case 13:
                by7 by7Var = (by7) obj;
                if (by7Var.e.getAdapter() instanceof u14) {
                    a34 a34Var = ((u14) by7Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !a34Var.x1) {
                        if (i2 == 0 && a34Var.w1) {
                            a34Var.O(true, true, false);
                            break;
                        }
                    } else {
                        a34Var.O(true, false, i2 == 1);
                        break;
                    }
                }
                by7Var.e.x(i2, false);
                break;
            case 14:
                bb8 bb8Var = (bb8) obj;
                m8 m8Var = bb8Var.L;
                if (m8Var != null && m8Var.isShowing()) {
                    bb8Var.L.d(true);
                }
                if (i2 == 0) {
                    jj.I(bb8Var.getParentActivity(), bb8Var.I.a(), new xa8(bb8Var, (byte) 4));
                    break;
                } else {
                    bb8Var.Z(bb8Var.b, bb8Var.c, true, 0);
                    bb8Var.finishFragment();
                    break;
                }
                break;
            case 15:
                qc8 qc8Var = (qc8) obj;
                m8 m8Var2 = qc8Var.n0;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    qc8Var.n0.d(true);
                }
                if (i2 == 0) {
                    jj.I(qc8Var.getParentActivity(), qc8Var.V.a(), new ic8(qc8Var, b2));
                    break;
                } else {
                    qc8Var.i0(0, true);
                    break;
                }
                break;
            case 16:
                a77 a77Var = (a77) obj;
                int i3 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    hl.d3(new aa7((Object) kba.B(i2), a77.B0(a77Var.k), a77Var.e1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 17:
                ((nr8) obj).b.x(i2, true);
                break;
            case 18:
                hoc hocVar = (hoc) obj;
                if (hocVar.V == null && view.getAlpha() != 0.0f) {
                    hocVar.c(i2, true);
                    break;
                }
                break;
            case 19:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                if (i2 == 0) {
                    vu8 vu8Var = profileActivity.O;
                    if (!vu8Var.F1) {
                        if (yma.t0(vu8Var.getClosestTab())) {
                            vu8 vu8Var2 = profileActivity.O;
                            profileActivity.O.U0(vu8Var2.s1(vu8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().k5()) {
                            profileActivity.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                            qfb D = qfb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new uu8(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new io8((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (yma.t0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    vu8 vu8Var3 = profileActivity.O;
                    int s1 = vu8Var3.s1(vu8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(s1, a);
                    k61 k61Var = profileActivity.D5;
                    if (k61Var != null) {
                        k61Var.run();
                        profileActivity.D5 = null;
                    }
                    w21.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<a77> actionModeSelected = profileActivity.O.getActionModeSelected();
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
                        aa7 aa7Var = new aa7((Object) profileActivity, a, s1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(s1, a, arrayList2);
                        e31.b0(profileActivity).K(R.raw.chats_archived, hl.T2(xd6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), xd6.M0(2131743532, null), aa7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    k61 k61Var2 = profileActivity.D5;
                    if (k61Var2 != null) {
                        k61Var2.run();
                        profileActivity.D5 = null;
                    }
                    w21.e();
                    boolean z3 = profileActivity.O.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<a77> actionModeSelected2 = profileActivity.O.getActionModeSelected();
                    if (actionModeSelected2 != null) {
                        i = 0;
                        for (int i5 = 0; i5 < actionModeSelected2.size(); i5++) {
                            TL_stories.StoryItem storyItem2 = actionModeSelected2.valueAt(i5).l;
                            if (storyItem2 != null) {
                                arrayList3.add(storyItem2);
                                i++;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    profileActivity.O.E(false);
                    if (z3) {
                        profileActivity.O.f1(8);
                    }
                    if (!arrayList3.isEmpty()) {
                        boolean[] zArr2 = new boolean[arrayList3.size()];
                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                            TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList3.get(i6);
                            zArr2[i6] = storyItem3.pinned;
                            storyItem3.pinned = z3;
                        }
                        profileActivity.getMessagesController().O1().q0(e, arrayList3, false);
                        boolean[] zArr3 = {false};
                        boolean z4 = z3;
                        profileActivity.D5 = new k61((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        nc7 nc7Var = new nc7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? e31.b0(profileActivity).L(R.raw.contact_check, xd6.G(i, "StorySavedTitle", new Object[0]), xd6.M0(2131744130, null), xd6.M0(2131743532, null), nc7Var).j() : e31.b0(profileActivity).J(R.raw.chats_archived, xd6.G(i, "StoryArchived", new Object[0]), xd6.M0(2131743532, null), 5000, false, nc7Var).j()).w = new er8(profileActivity, zArr3, (byte) 13);
                        break;
                    }
                }
                break;
            case 20:
                f39 f39Var = ((q29) obj).h;
                u75 u75Var = f39Var.d;
                ArrayList arrayList4 = f39Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    f39Var.w = true;
                    f39Var.h.a(i2, true);
                    int i7 = ((o29) arrayList4.get(i2)).d;
                    int K0 = u75Var.K0();
                    if ((u75Var.m(i7) != null || Math.abs(i7 - K0) <= f39Var.r * 9) && qia.c()) {
                        i29 i29Var = new i29(f39Var.getContext());
                        i29Var.a = ((o29) arrayList4.get(i2)).d;
                        u75Var.v0(i29Var);
                        break;
                    } else {
                        f39Var.c.F0();
                        my6 my6Var = f39Var.f;
                        my6Var.b = K0 < i7 ? (byte) 0 : (byte) 1;
                        my6Var.k(i7, 0, false, false);
                        break;
                    }
                }
                break;
            case 21:
                xi xiVar = (xi) obj;
                EditTextBoldCursor editTextBoldCursor = xiVar.m1;
                hl.u1(editTextBoldCursor);
                xiVar.n1.a(Integer.valueOf(i2), editTextBoldCursor.getText().toString());
                xiVar.dismiss();
                break;
            case 22:
                ((nk9) obj).Q.b4(i2);
                break;
            case 23:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i8 = ScrollSlidingTextTabStrip.p0;
                scrollSlidingTextTabStrip.g(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 24:
                zua zuaVar = ((ava) obj).e2;
                int i9 = zua.w;
                zuaVar.a(i2);
                break;
            case 25:
                ((zua) obj).a(i2);
                break;
            case 26:
                q5b q5bVar = (q5b) obj;
                q5bVar.i0.F(i2);
                q5bVar.o0(i2, true);
                break;
            case 27:
                iec iecVar = (iec) obj;
                int i10 = iecVar.b.i.q;
                if (i10 == 2) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    ph0.e().b(false);
                    iecVar.updateAppUpdateViews(i2, true);
                    break;
                } else if (i10 == 3) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    ph0 e2 = ph0.e();
                    if (e2.j) {
                        HttpGetFileTask httpGetFileTask = e2.l;
                        if (httpGetFileTask != null) {
                            httpGetFileTask.cancel(false);
                        }
                        e2.j = false;
                        lq7.e().k(lq7.T4, new Object[0]);
                    }
                    iecVar.updateAppUpdateViews(i2, true);
                    break;
                } else {
                    File g = a.a.g();
                    if (g != null) {
                        hl.t2(g, "Telegram.apk", "application/vnd.android.package-archive", iecVar.d, null, false);
                        break;
                    }
                }
                break;
            default:
                mzc mzcVar = (mzc) obj;
                EditText editText = mzcVar.a;
                TextView[] textViewArr = mzcVar.O;
                TextView textView = textViewArr[i2];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i2].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    mzcVar.a();
                    mzcVar.a();
                    Runnable runnable = mzcVar.r;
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
